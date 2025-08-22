package com.example.login.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;


    //유저 생성
    @PostMapping
    public ResponseEntity<Long> addUser(@RequestBody UserRequest request)
    {
        Long id =userService.createUser(request);
        return ResponseEntity.ok(id);

    }

    //유저 조회
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long userId)
    {
        UserResponse userresponse = userService.getUserById(userId);
        return ResponseEntity.ok(userresponse);
    }


}
