package com.example.demo.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.exeptions.CreateUserException;
import com.exeptions.LoginException;

import jakarta.annotation.PostConstruct;

@Service
public class UserService {

    @Autowired
    UserRepository uRepo;

    @Autowired
    PasswordEncoder pswdEncoder;

    @PostConstruct
    public void init(){
        if (uRepo.count() == 0) {
            User admin = new User("admin","admin",pswdEncoder.encode("PuertaRedonda123"),"ROLE_ADMIN");
            uRepo.save(admin);
        }
    }

    public User addUser(String name, String mail, String password) throws CreateUserException{
        if (!uRepo.existsByEmail(mail)){
            User usr = new User(name, mail, pswdEncoder.encode(password), "ROLE_USER");
            uRepo.save(usr);
            return usr;
        }else{
            throw new CreateUserException("User with this mail already exists");
        }  
    }

    public User addManager(String name, String mail, String password) throws CreateUserException{
        if (!uRepo.existsByEmail(mail)){
            User usr = new User(name, mail, pswdEncoder.encode(password), "ROLE_MANGR");
            uRepo.save(usr);
            return usr;
        }else{
            throw new CreateUserException("User with this mail already exists");
        }        
    }

    public String getUserRole(String email){
        return uRepo.findByEmail(email).getRole();
    }

    public Boolean login(String email, String pswd) throws LoginException {
        User usr = uRepo.findByEmail(email);
        if ( usr == null ){
            throw new LoginException("User does not exist");
        }else if ( !pswdEncoder.matches(pswd , usr.getPassword()) ){
            throw new LoginException("Wrong password");
        }
        return true;
    }
}
