package com.guru.jobportal.Service;

import com.guru.jobportal.Model.User;

import java.util.ArrayList;
import java.util.Optional;

public interface UserService {

    User register(User user);
    void deleteUser(int id);
    void updateUser(User user,int id);
    ArrayList<User> getAll();
    User getUserById(int id);
}
