package com.example.dockerapi.service;

import com.example.dockerapi.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public String checkDb(){
        try{
            userRepository.checkConnection();
            return "Database connection is successful!";
        }catch(Exception e){
            return "Database connection failed!";
        }
    }

    //要件１：GET
    public Map<String, Object> getUser(int userId){
        try{
            return userRepository.findById(userId);
        }catch(Exception e){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found: " + userId
            );
        }
    }

    //要件２：POST
    public Map<String, Object> createUser(Map<String, String> body){
        String name = body.get("name");
        String email = body.get("email");

        int id = userRepository.insert(name, email);

        return Map.of(
                "id", id,
                "name", name,
                "email", email
        );
    }

    //要件３：PUT
    public Map<String, Object> updateUser(int userId, Map<String, String> body){
        String name = body.get("name");
        String email = body.get("email");

        int updated = userRepository.update(userId, name, email);

        if(updated == 0){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found: " + userId
            );
        }

        return Map.of(
                "id", userId,
                "name", name,
                "email", email
        );
    }

    //要件４：DELETE
    public Map<String, String> deleteUser(int userId){
        int deleted = userRepository.delete(userId);

        if(deleted == 0){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found: " + userId
            );
        }

        return Map.of(
                "message", "User deleted successfully"
        );
    }
}