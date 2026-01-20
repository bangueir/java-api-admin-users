package com.banguera.demo.services;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banguera.demo.models.UserModel;
import com.banguera.demo.repositories.UserRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public ArrayList<UserModel> getAllUsers(){
        return (ArrayList<UserModel>)userRepository.findAll();
    } 

    public UserModel saveUser(UserModel user){
        return userRepository.save(user);
    }

    public UserModel getUserById(Integer id){
        if (userRepository.findById(id).isEmpty())
            throw new EntityNotFoundException("Requested user does not found");
        return userRepository.findById(id).get();
    }

    public ArrayList<UserModel> getUserByUsername(String username){
        return userRepository.findByUsername(username);
    }

    public boolean deleteUser(Integer id){
        try {
            userRepository.deleteById(id);
            return true;
        }
        catch (Exception ex){
            return false;
        }
    }
    
}
