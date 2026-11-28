package com.ps016.auth.service;

import com.ps016.auth.model.User;
import com.ps016.auth.repo.UserRepository;
import com.ps016.auth.security.JwtService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {
  @Test void loginReturnsJwtForValidPassword(){
    UserRepository repo=Mockito.mock(UserRepository.class);
    User user=new User(1L,"Demo","demo@test.com",new BCryptPasswordEncoder().encode("pass"),"USER","123");
    Mockito.when(repo.findByEmail("demo@test.com")).thenReturn(Optional.of(user));
    AuthService service=new AuthService(repo,new BCryptPasswordEncoder(),new JwtService());
    var result=service.login("demo@test.com","pass");
    assertNotNull(result.get("token"));
  }
}
