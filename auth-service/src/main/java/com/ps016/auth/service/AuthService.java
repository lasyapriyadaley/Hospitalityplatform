package com.ps016.auth.service;

import com.ps016.auth.model.User;
import com.ps016.auth.repo.UserRepository;
import com.ps016.auth.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class AuthService {
    private final UserRepository repo; private final PasswordEncoder encoder; private final JwtService jwt;
    public AuthService(UserRepository repo, PasswordEncoder encoder, JwtService jwt){this.repo=repo;this.encoder=encoder;this.jwt=jwt;}

    public Map<String,Object> signup(String name,String email,String password,String phone){
        if(repo.findByEmail(email).isPresent()) throw new IllegalArgumentException("Email already registered");
        User u=repo.save(new User(null,name,email,encoder.encode(password),"USER",phone));
        return response(u);
    }
    public Map<String,Object> adminSignup(String name,String email,String password,String phone,String code){
        if(!"PS016-ADMIN".equals(code)) throw new IllegalArgumentException("Invalid admin signup code");
        if(repo.findByEmail(email).isPresent()) throw new IllegalArgumentException("Email already registered");
        User u=repo.save(new User(null,name,email,encoder.encode(password),"ADMIN",phone));
        return response(u);
    }
    public Map<String,Object> login(String email,String password){
        User u=repo.findByEmail(email).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));
        if(!encoder.matches(password,u.getPassword())) throw new IllegalArgumentException("Invalid email or password");
        return response(u);
    }
    private Map<String,Object> response(User u){return Map.of("token",jwt.generate(u),"user",Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole(),"phone",u.getPhone()==null?"":u.getPhone()));}
}
