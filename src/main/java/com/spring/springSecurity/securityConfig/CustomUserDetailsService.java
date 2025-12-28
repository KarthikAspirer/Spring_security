package com.spring.springSecurity.securityConfig;

import com.spring.springSecurity.entity.ResetPassword;
import com.spring.springSecurity.entity.User;
import com.spring.springSecurity.entity.UserPojo;
import com.spring.springSecurity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
       User userInDb = userRepository.findByUserName(userName)
                .orElseThrow(()->new RuntimeException("Not able to find User"));
        return new CustomUserDetails(
                userInDb.getUserName(),
                userInDb.getPassword(),
                userInDb.getRole()
        );
    }
    public String addUser(UserPojo userPojo) {

        User appUser = new User(
                userPojo.getUserName(),
               passwordEncoder.encode(userPojo.getPassword()),
                userPojo.getRole()

               );
        userRepository.save(appUser);
        return "user is created";
    }

//    public String resetPassword(ResetPassword resetPassword) {
//        Optional<User> appUser = userRepository.findByEmailAddress(resetPassword.getEmailAddress());
//        Optional<PasswordReset>  passwordReset = passwordTokenRepo.findByEmail(resetPassword.getEmailAddress());
//    }
}
