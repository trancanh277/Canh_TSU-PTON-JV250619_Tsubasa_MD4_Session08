package com.example.md4_session08.controller;

import com.example.md4_session08.model.dto.request.UserDTO;
import com.example.md4_session08.model.dto.respone.UserLoginResponse;
import com.example.md4_session08.model.entity.User;
import com.example.md4_session08.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDTO userDTO) {
        User user = userService.register(userDTO);
        if (user == null) {
            return new ResponseEntity<>("Username existed , register failed !", HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(user, HttpStatus.OK);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDTO userDTO) {
        UserLoginResponse userLoginResponse = userService.login(userDTO);
        if (userLoginResponse == null){
            return new ResponseEntity<>("Username or password does not exist !", HttpStatus.BAD_REQUEST);
        }else {
            return new ResponseEntity<>(userLoginResponse, HttpStatus.OK);
        }
    }
}

