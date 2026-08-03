package com.thalesfreitas.barber.barber_manager.model;

import com.thalesfreitas.barber.barber_manager.enums.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "E-mail inválido!")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "CPF inválido!")
    @Column(nullable = false, unique = true)
    private String cpf;

    @NotBlank(message = "Nome inválido!")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Senha inválida!")
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Informe a função do usuário!")
    @Column(nullable = false)
    private UserRole userRole;

    //We need to create this Constructor, because, in AuthenticationController, for to register the user (Method register()), need a declared specific Constructor with email, cpf, name, password and userRole.
    public User(String email, String cpf, String name, String password, UserRole userRole) {
        this.email = email;
        this.cpf = cpf;
        this.name = name;
        this.password = password;
        this.userRole = userRole;
    }

    //==========================================================
    //=========== UserDetails Methods Implementation ===========
    //==========================================================

    //Gets the Authorities (Permissions)
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if(this.userRole == UserRole.ADMIN)
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"));
        if(this.userRole == UserRole.RECEPCIONIST)
            return List.of(new SimpleGrantedAuthority("ROLE_RECEPCIONIST"));

        return List.of(new SimpleGrantedAuthority("ROLE_BARBER"));
    }

    //Gets the login (email, username, nickname, ...)
    @Override
    public String getUsername() {
        return this.cpf;
    }

    //For expired account
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    //For locked account (conta trancada)
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    //For expired password (senha expirada)
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    //For enabled user (usuário habilitado)
    @Override
    public boolean isEnabled() {
        return true;
    }
}