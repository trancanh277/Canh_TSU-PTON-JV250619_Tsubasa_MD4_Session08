package com.example.md4_session08.service;

import com.example.md4_session08.model.dto.request.UserDTO;
import com.example.md4_session08.model.dto.respone.UserLoginResponse;
import com.example.md4_session08.model.entity.Role;
import com.example.md4_session08.model.entity.User;
import com.example.md4_session08.repository.UserRepository;
import com.example.md4_session08.security.jwt.JWTProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Lazy
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleService roleService;
    @Autowired
    private JWTProvider jwtProvider;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User getUserByName(String username) {
        return userRepository.findByUsername(username);
    }

    public User register(UserDTO userDTO) {
        User userExist = userRepository.findByUsername(userDTO.getUsername());
        if (userExist != null) {
            return null;
        } else {
            Role role = roleService.findByRoleName("USER");
            User newUser = User.builder()
                    .username(userDTO.getUsername())
                    .password(passwordEncoder.encode(userDTO.getPassword()))
                    .role(role)
                    .build();
            try {
                return userRepository.save(newUser);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public UserLoginResponse login(UserDTO userDTO) {
        User userLogin = userRepository.findByUsername(userDTO.getUsername());
        if (userLogin != null && passwordEncoder.matches(userDTO.getPassword(), userLogin.getPassword())) {
            return UserLoginResponse
                    .builder()
                    .username(userLogin.getUsername())
                    .token(jwtProvider.generateToken(userDTO.getUsername()))
                    .build();
        }
        return null;
    }

public String updatePassword(User user, String oldPassword, String newPassword, String confirmPassword) {
    if (passwordEncoder.matches(oldPassword, user.getPassword()) && newPassword.equals(confirmPassword)) {
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return "Password updated successfully.";
    } else if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
        return "Old password is incorrect.";
    } else {
        return "New password and confirm password do not match.";
    }
}

}
