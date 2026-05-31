package com.jj.mokitodemo.service;

import com.jj.mokitodemo.beans.Users;
import com.jj.mokitodemo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Users> findAllUsers() {
      return this.userRepository.findAll();
    }

    public Users saveUsers(Users user) {
       return  this.userRepository.save(user);
    }

    public void deleteUser(int id) {
        Users user = this.userRepository.findById(id).orElse(new Users());
        this.userRepository.delete(user);
    }

    public Users finduserbyid(int id) {
        return this.userRepository.findById(id).get();
    }

    private boolean privateMethod(String name){
        return true;
    }

    public  String  ExceptionMethod(String name){
         throw new RuntimeException("Exception scenario");
    }
}
