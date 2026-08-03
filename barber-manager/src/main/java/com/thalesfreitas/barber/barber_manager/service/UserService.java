package com.thalesfreitas.barber.barber_manager.service;

import com.thalesfreitas.barber.barber_manager.dto.RegisterDTO;
import com.thalesfreitas.barber.barber_manager.model.User;
import com.thalesfreitas.barber.barber_manager.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //Polymorphism here. User implements UserDetails, so it is ok with direct returning (User) that comes from UserRepository.
        return userRepository.findByCpf(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado!"));
    }

    public User register(RegisterDTO data) {
        //If the CPF already exists, launch an exception.
        if(userRepository.findByCpf(data.cpf()).isPresent()) throw new RuntimeException("CPF já cadastrado!");

        //Encode the password
        String encodedPassword = passwordEncoder.encode(data.password());

        //Create a new user
        User newUser = new User(data.email(), data.cpf(), data.name(), encodedPassword, data.role());

        return userRepository.save(newUser);
    }

    public List<User> findAll() { return userRepository.findAll(); }
}