package com.ps016.auth.controller;

import com.ps016.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service; public AuthController(AuthService service){this.service=service;}
    @PostMapping("/signup") public ResponseEntity<?> signup(@RequestBody SignupRequest r){return handle(()->service.signup(r.name,r.email,r.password,r.phone));}
    @PostMapping("/admin/signup") public ResponseEntity<?> adminSignup(@RequestBody AdminSignupRequest r){return handle(()->service.adminSignup(r.name,r.email,r.password,r.phone,r.code));}
    @PostMapping("/login") public ResponseEntity<?> login(@RequestBody LoginRequest r){return handle(()->service.login(r.email,r.password));}
    private ResponseEntity<?> handle(java.util.function.Supplier<Map<String,Object>> action){try{return ResponseEntity.ok(action.get());}catch(Exception e){return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));}}
    public record SignupRequest(String name,String email,String password,String phone){}
    public record AdminSignupRequest(String name,String email,String password,String phone,String code){}
    public record LoginRequest(String email,String password){}
}