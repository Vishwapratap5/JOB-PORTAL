package com.guru.jobportal.Service.Implementations;

import com.guru.jobportal.DAO.UserDAO;
import com.guru.jobportal.Exceptions.CustomExceptions.NoUserFoundException;
import com.guru.jobportal.Exceptions.CustomExceptions.UserAlreadyExistException;
import com.guru.jobportal.Model.User;
import com.guru.jobportal.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private UserDAO userDAO;
    @Override
    public User register(User user) {
        if(userDAO.findByEmail(user.getEmail()).isPresent()){
            throw new UserAlreadyExistException("User Already Exist");
        }else{
            return userDAO.save(user);
        }

    }
    /**********************************************/
    @Override
    public void deleteUser(int id) {
        if(userDAO.findById(id).isPresent()) {
            throw new NoUserFoundException("There is no user..!");
        }
        userDAO.deleteById(id);
    }
    /**********************************************/
    @Override
    public void updateUser(User user,int id) {
        if(userDAO.findById(id).isPresent()) {
            throw new NoUserFoundException("There is no user..!");
        }
        userDAO.save(user);
    }
    /**********************************************/
    @Override
    public ArrayList<User> getAll() {
        if(userDAO.findAll().isEmpty()) {
            throw new NoUserFoundException("There is no user..!");
        }
        return (ArrayList<User>) userDAO.findAll();
    }
    /**********************************************/
    @Override
    public User getUserById(int id) {
        return userDAO.findById(id)
                .orElseThrow(() -> new NoUserFoundException("There is no user..!"));
    }


}
