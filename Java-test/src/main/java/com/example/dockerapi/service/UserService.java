package com.example.dockerapi.service;

import com.example.dto.CreateUserRequest;
import com.example.dto.UpdateUserRequest;
import com.example.dto.UserDto;
import com.example.dockerapi.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    // GET
    public UserDto getUser(int userId){
    try{
        return userRepository.findById(userId);
    }catch(Exception e){
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "User not found: " + userId
        );
    }
}

    // POST
    public UserDto createUser(CreateUserRequest request){

        int id = userRepository.insert(
                request.getName(),
                request.getEmail()
        );

        return new UserDto(
                id,
                request.getName(),
                request.getEmail()
        );
    }

    // PUT
    public UserDto updateUser(int userId, UpdateUserRequest request){

        int updated = userRepository.update(
                userId,
                request.getName(),
                request.getEmail()
        );

        if(updated == 0){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found: " + userId
            );
        }

        return new UserDto(
                userId,
                request.getName(),
                request.getEmail()
        );
    }

    // DELETE
    public String deleteUser(int userId){

        int deleted = userRepository.delete(userId);

        if(deleted == 0){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found: " + userId
            );
        }

        return "User deleted successfully";
    }
}