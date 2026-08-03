package com.ecom.ecom;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@RestController
public class UserController {
//    private List<User> userList = new ArrayList<>();
    private final UserService userService;

   @GetMapping("/api/users")
    public ResponseEntity<List<User>> getAllUsers(){
        return new ResponseEntity<>(userService.fetchAllUser(),
                                    HttpStatus.OK);

    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id){
        return userService.fetchAUser(id).
                map(ResponseEntity::ok).
                orElseGet(()-> ResponseEntity.notFound().build());

    }

    @PostMapping("/api/users")
    public ResponseEntity<String> createUser(@RequestBody  User user ){
//        long nextId = (long) (userService.fetchAllUser().size() + 1);
//        user.setId(nextId);
        userService.addUser(user);
        return ResponseEntity.ok("User Added successfully");

    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
                                           @RequestBody  User updatedUser){
       boolean updated= userService.updateUser(id, updatedUser);
       if(updated)
           return ResponseEntity.ok("user Added successfully");
       return ResponseEntity.notFound().build();

    }


}
