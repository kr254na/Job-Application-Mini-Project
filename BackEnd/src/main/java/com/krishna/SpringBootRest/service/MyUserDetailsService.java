package com.krishna.SpringBootRest.service;

import com.krishna.SpringBootRest.model.User;
import com.krishna.SpringBootRest.model.UserPrincipal;
import com.krishna.SpringBootRest.repository.JobRepo;
import com.krishna.SpringBootRest.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService
{
    @Autowired
    UserRepo repo;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
        User user=repo.findByUsername(username);
        if(user==null)
            throw new UsernameNotFoundException("User 404");
        return new UserPrincipal(user);
    }
    public User saveUser(User user)
    {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
}

