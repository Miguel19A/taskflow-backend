package com.taskflow.controller;

import com.taskflow.entity.User;
import com.taskflow.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;


    public UserController(UserService userService){
        this.userService = userService;

    }


    @PostMapping
    public User saveUser(@RequestBody User user){

        return userService.saveUser(user);
    }

    @GetMapping
    public List<User> findAll(){

        return  userService.findAll();

    }


    @GetMapping("/{id}")
    public Optional<User> findById(@PathVariable Long id){

        return userService.findById(id);

    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){

         userService.deleteById(id);

    }

    @PutMapping("/{id}")
    public  User  upDate(@RequestBody User user, @PathVariable Long id){

       return userService.upDate(user, id);

    }



}
