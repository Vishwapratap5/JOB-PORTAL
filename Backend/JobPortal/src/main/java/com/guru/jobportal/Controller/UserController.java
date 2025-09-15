package com.guru.jobportal.Controller;

import com.guru.jobportal.Model.User;
import com.guru.jobportal.Service.Implementations.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@Controller
@RequestMapping("/app")
@AllArgsConstructor
public class UserController{
    
 
    private UserServiceImpl userServiceImpl;

    @PostMapping("/register")
    public ResponseEntity<User> RegisterUser(@RequestBody User user) {
        User RegisteredUser=userServiceImpl.register(user);
        return new ResponseEntity<>(RegisteredUser, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<ArrayList<User>> getAllUsers(@RequestParam(value = "pageNum",required = false,defaultValue="1") int pageNum,
                                                       @RequestParam(value="pageSize",required = false,defaultValue="1") int pageSize,
                                                       @RequestParam(required = false) String sortBy,
                                                       @RequestParam (required = false)String sortOrder
                                                       ) {

        ArrayList<User> users=userServiceImpl.getAll(pageNum,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> DeleteUser(@PathVariable("id") int id)
    {
        userServiceImpl.deleteUser(id);
        return new ResponseEntity<>("User with id :: "+id+" deleted..!", HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateUser(@PathVariable int id,@RequestBody User user) {
        userServiceImpl.updateUser(user, id);
        return new ResponseEntity<>("User with id :: "+id+" updated..!", HttpStatus.OK);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<User> getOneUser(@PathVariable("id") int id)
    {
        User user=userServiceImpl.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
}
