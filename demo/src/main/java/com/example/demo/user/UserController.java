package com.example.demo.user;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.LoginRequest;
import com.example.demo.security.JwtService;
import com.exceptions.CreateUserException;
import com.exceptions.LoginException;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    UserService uServ;

    @Autowired
    JwtService jwtServ;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest loginRequest) throws LoginException{

        String email = loginRequest.getEmail();
        String pswd = loginRequest.getPassword();
        uServ.login(email, pswd);
        Map<String, String> tok = new HashMap<>();
        tok.put("token", jwtServ.generateToken(email,  uServ.getUserRole(email)));
        return ResponseEntity.ok(tok);

    }

    @PostMapping("/add-user")
    public ResponseEntity<?> addUser() throws CreateUserException{

        return ResponseEntity.ok(uServ.addUser("name", "mail@mamaguebo.com","pswd")); 

    }

    @PostMapping("/add-manager")
    public ResponseEntity<?> addManager() throws CreateUserException{
        
        return ResponseEntity.ok(uServ.addUser("name", "mail@pinochet.com","pswd")); 
        
    }

    @GetMapping("/get-user")
    public ResponseEntity<String> getUser(){
        System.out.println("************\nmamaguebaso\n************");
        return ResponseEntity.ok("bien ahi mamaguebaso termonuclear");
    }
}
