package com.ecom.ecom.controller;

import com.ecom.ecom.model.User;
import com.ecom.ecom.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
//    private List<User> userList = new ArrayList<>();
    private final UserService userService;

   @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        return new ResponseEntity<>(userService.fetchAllUser(),
                                    HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id){
        return userService.fetchAUser(id).
                map(ResponseEntity::ok).
                orElseGet(()-> ResponseEntity.notFound().build());

    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody  User user ){
//        long nextId = (long) (userService.fetchAllUser().size() + 1);
//        user.setId(nextId);
        userService.addUser(user);
        return ResponseEntity.ok("User Added successfully");

    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
                                           @RequestBody  User updatedUser){

       boolean updated= userService.updateUser(id, updatedUser);
       if(updated)
           return ResponseEntity.ok("user edited successfully");
       return ResponseEntity.notFound().build();

    }


}
