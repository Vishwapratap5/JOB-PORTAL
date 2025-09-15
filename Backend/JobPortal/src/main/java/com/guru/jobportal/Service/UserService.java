package com.guru.jobportal.Service;

import com.guru.jobportal.Model.User;

import java.util.ArrayList;

public interface UserService {

    User register(User user);
    void deleteUser(int id);
    void updateUser(User user,int id);
    ArrayList<User> getAll(int  pageNum, int pageSize,String sortBy,String sortOrder);
    User getUserById(int id);
}
