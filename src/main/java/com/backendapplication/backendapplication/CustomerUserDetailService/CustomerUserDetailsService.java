package com.backendapplication.backendapplication.CustomerUserDetailService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.backendapplication.backendapplication.Entites.CustomerEntity;
import com.backendapplication.backendapplication.repository.Customerrepository;

@Service
public class CustomerUserDetailsService implements UserDetailsService {

    @Autowired
    private Customerrepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) {

        CustomerEntity customer = repository.findByEmailId(email)
                .orElseThrow(() -> new UsernameNotFoundException("Customer not found"));

        return new User(
    customer.getEmailId(),
    customer.getPassword(),
      List.of(new SimpleGrantedAuthority("ROLE_" + customer.getRole()))
);
    }
}
