package com.sadhik.springSecurityJwt.Service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sadhik.springSecurityJwt.Model.UserPrinciple;
import com.sadhik.springSecurityJwt.Model.Users;
import com.sadhik.springSecurityJwt.Repo.UserRepo;

@Service
public class UsersDetailsServiceImpl implements UserDetailsService {

    private final UserRepo userRepository;

public UsersDetailsServiceImpl(UserRepo userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

Users user = userRepository.findByUsername(username);
if(user == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

        return new UserPrinciple(user);
    }
    
}
