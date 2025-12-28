package com.spring.springSecurity.securityConfig;

import com.spring.springSecurity.entity.ResetPassword;
import com.spring.springSecurity.entity.User;
import com.spring.springSecurity.entity.UserPojo;
import com.spring.springSecurity.util.JWTUtil;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/security")
@AllArgsConstructor
public class SecurityController {

  private final  JWTUtil jwtUtil;
  private final AuthenticationManager authenticationManager;
  private final CustomUserDetailsService customUserDetailsService;


    @PostMapping("/addUser")
    //http://localhost:8080/security/addUser
    public ResponseEntity<?> addUser(@RequestBody UserPojo userPojo){
        System.out.println(userPojo);
        System.out.println("Security Controller");
        return ResponseEntity.ok(customUserDetailsService.addUser(userPojo));
    }
    @PostMapping("/authenticate")
    //http://localhost:8080/security/authenticate
    public String generateJWTToken(@RequestBody UserPojo userPojo){
        try{
            authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(userPojo.getUserName(),userPojo.getPassword()));
        } catch (Exception e) {
            throw e;
        }
     //   System.out.println(jwtUtil.generateToken(userPojo.getUserName()));
     return jwtUtil.generateToken(userPojo.getUserName());
    }
//    @PostMapping("/resetPassword")
//    public ResponseEntity<?> resetPassword(@RequestBody ResetPassword resetPassword){
//        return ResponseEntity.ok(customUserDetailsService.resetPassword(resetPassword));
//    }

}
