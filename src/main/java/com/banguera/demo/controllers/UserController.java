
package com.banguera.demo.controllers;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.banguera.demo.services.UserService;
import com.banguera.demo.models.UserModel;


@RestController
@RequestMapping("users")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping()
    public ArrayList<UserModel> getAllUsers(){
        return userService.getAllUsers();

    }

     @PostMapping()
    public UserModel saveUser(@RequestBody UserModel userModel){
        return userService.saveUser(userModel);

    }

    @GetMapping(path = "/{id}")
    public Optional<UserModel> getUserById(@PathVariable("id") Integer id){
        return userService.getUserById(id);

    }

    @GetMapping(path = "/find")
    public ArrayList<UserModel> getUserByUsername(@RequestParam("username") String username){
        return userService.getUserByUsername(username);

    }

    @DeleteMapping(path = "/{id}")
    public String deleteUser(@PathVariable("id") Integer id){
        boolean result = userService.deleteUser(id);
        return  "Delete";

    }





    
}