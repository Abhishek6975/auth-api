package com.techpluse.controllerTest.UserController;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.techpluse.dtos.UserDto;
import com.techpluse.entities.User;
import com.techpluse.repositries.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    UserRepository userRepository;

    @Test
    @WithMockUser
    void createUser_shouldReturn201() throws Exception {

        UserDto dto = UserDto.builder()
                .name("Abhishek")
                .email("abhi@gmail.com")
                .password("password123")
                .build();

        mockMvc.perform(post("/api/v1/user")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

//    @Test
//    @WithMockUser
//    void createUser_shouldReturn400_whenEmailMissing() throws Exception {
//
//        UserDto dto = UserDto.builder()
//                .name("Abhishek")
//                .password("password123")
//                .build();
//
//        mockMvc.perform(post("/api/v1/user")
//                        .with(csrf())
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(dto)))
//                .andExpect(status().isBadRequest());
//    }

    @Test
    @WithMockUser
    void createUser_shouldReturn409_whenEmailAlreadyExists() throws Exception {
        User user = new User();
        user.setEmail("duplicate@gmail.com");
        user.setName("Existing");
        user.setPassword("password");

        userRepository.save(user);

        UserDto dto = UserDto.builder()
                .name("New")
                .email("duplicate@gmail.com")
                .password("password123")
                .build();

        mockMvc.perform(post("/api/v1/user")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser
    void getUserByEmail_shouldReturn200() throws Exception {

        mockMvc.perform(get("/api/v1/user/email/abhi@gmail.com"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser
    void getUserByEmail_shouldReturn404_whenNotFound() throws Exception {

        mockMvc.perform(get("/api/v1/user/email/notfound@gmail.com"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    void getUserById_shouldReturn200() throws Exception {

        User user = new User();
        user.setEmail("test@gmail.com");
        user.setName("Test");
        user.setPassword("password");

        User saved = userRepository.save(user);

        mockMvc.perform(get("/api/v1/user/" + saved.getId()))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser
    void getUserById_shouldReturn404() throws Exception {

        mockMvc.perform(get("/api/v1/user/" + UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    void updateUser_shouldReturn204() throws Exception {

        User user = new User();
        user.setEmail("update@gmail.com");
        user.setName("Old Name");
        user.setPassword("password");

        User saved = userRepository.save(user);

        UserDto dto = UserDto.builder()
                .name("New Name")
                .build();

        mockMvc.perform(put("/api/v1/user/" + saved.getId())
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser
    void updateUser_shouldReturn404_whenNotFound() throws Exception {

        UUID id = UUID.randomUUID();

        mockMvc.perform(put("/api/v1/user/" + id)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    void deleteUser_shouldReturn204() throws Exception {

        User user = new User();
        user.setEmail("delete@gmail.com");
        user.setName("Delete");
        user.setPassword("password");

        User saved = userRepository.save(user);

        mockMvc.perform(delete("/api/v1/user/" + saved.getId())
                        .with(csrf()))
                .andExpect(status().isOk());
    }



    @Test
    @WithMockUser
    void deleteUser_shouldReturn404() throws Exception {

        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/api/v1/user/" + id)
                        .with(csrf()))
                .andExpect(status().isNotFound());
    }






}