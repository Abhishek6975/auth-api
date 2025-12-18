package com.techpluse.controllerTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techpluse.dtos.LoginRequest;
import com.techpluse.dtos.UserDto;
import com.techpluse.entities.Role;
import com.techpluse.entities.User;
import com.techpluse.repositries.RoleRepository;
import com.techpluse.repositries.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Set;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setup() {
        userRepository.deleteAll();
        roleRepository.deleteAll();

        Role userRole = new Role();
        userRole.setName("USER");
        roleRepository.save(userRole);

        userRepository.deleteAll();
    }

    @Test
    void registerUser_shouldReturn409_whenEmailAlreadyExists() throws Exception {

        User user = new User();
        user.setName("Existing");
        user.setEmail("abhi@gmail.com");
        user.setPassword("password");
        user.setEnable(true);
        userRepository.save(user);

        UserDto dto = UserDto.builder()
                .name("New User")
                .email("abhi@gmail.com")
                .password("password123")
                .build();

        mockMvc.perform(post("/api/v1/auth/register")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict());
    }
    @Test
    void login_shouldReturn200_whenCredentialsCorrect() throws Exception {

        Role userRole = roleRepository.findByName("USER")
                .orElseGet(() -> roleRepository.save(new Role(null, "USER")));

        User user = new User();
        user.setName("Abhishek");
        user.setEmail("abhi@gmail.com");
        user.setPassword(passwordEncoder.encode("password123")); // ✅ encoded
        user.setEnable(true);
        user.setRoles(Set.of(userRole)); // ✅ role
        userRepository.save(user);

        LoginRequest request = LoginRequest.builder()
                .email("abhi@gmail.com")
                .password("password123")
                .build();

        mockMvc.perform(post("/api/v1/auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists());
    }


    @Test
    void login_shouldReturn401_whenInvalidPassword() throws Exception {

        LoginRequest request = LoginRequest.builder()
                .email("wrong@gmail.com")
                .password("wrongpass")
                .build();

        mockMvc.perform(post("/api/v1/auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void login_shouldReturn400_whenInvalidRequest() throws Exception {

        mockMvc.perform(post("/api/v1/auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }


}