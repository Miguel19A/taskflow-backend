package com.taskflow.service;

import com.taskflow.entity.User;
import com.taskflow.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;



@Service
public class UserService {
    private final UserRepository userRepository;


    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;

    }

    public User saveUser(User user){

        return  userRepository.save(user);

    }

    public List<User> findAll(){

        return userRepository.findAll();
    }


    public Optional<User> findById(Long id){

        return userRepository.findById(id);

    }


    public void deleteById(Long id){

        userRepository.deleteById(id);

    }

    public User upDate(User user, Long id){


      Optional<User> existingUser = findById(id);

      User userFound = existingUser.get();

       userFound.setName(user.getName());
       userFound.setEmail(user.getEmail());


       saveUser(userFound);


      return  userFound;

    }


}
