package com.banguera.demo.repositories;

import java.util.ArrayList;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.banguera.demo.models.UserModel;

@Repository
public interface UserRepository extends CrudRepository<UserModel, Integer> {

    //public abstract ArrayList<UserModel> findById(Integer id);
    public abstract ArrayList<UserModel> findByUsername(String username);
     
}