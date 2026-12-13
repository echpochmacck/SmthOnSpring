package com.smetanin.nms.security;

import com.smetanin.nms.entity.User;
import com.smetanin.nms.repository.UserRepository;
import com.smetanin.nms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByLogin(username);
        if(user == null) {
            throw new UsernameNotFoundException("invalid login or password");
        }else {
            return org.springframework.security.core.userdetails.User
                    .builder()
                    .username(user.getLogin())
                    .password(user.getPassword())
                    .roles(user.getRole().getName())
                    .build();
        }
    }
}
