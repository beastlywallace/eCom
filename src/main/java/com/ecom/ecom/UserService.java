package com.ecom.ecom;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private List<User> userList = new ArrayList<>();
    public List<User> fetchAllUser(){
        return userList;

    }

    public List<User> createUsers( User user ){
        user.setId((long) (userList.size() + 1));
        userList.add(user);
        return userList;

    }
}
