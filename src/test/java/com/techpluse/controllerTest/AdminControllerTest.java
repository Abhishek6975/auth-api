package com.techpluse.controllerTest;

import com.fasterxml.jackson.databind.ObjectMapper;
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
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Set;
import java.util.UUID;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @BeforeEach
    void setup() {

        userRepository.deleteAll();
        roleRepository.deleteAll();

        Role adminRole = new Role();
        adminRole.setName("ADMIN");
        roleRepository.save(adminRole);
    }

    // When Application is load Default Admin is Created No Need To Explicity Create Admin.
//    @Test
//    @WithMockUser(roles = "ADMIN")
//    void createAdmin_shouldReturn201() throws Exception {
//        UserDto dto = UserDto.builder()
//                .name("Admin User")
//                .email("admin@gmail.com")
//                .password("password123")
//                .build();
//
//        mockMvc.perform(post("/api/v1/admin/create-admin")
//                        .with(csrf())
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(dto)))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.email").value("admin@gmail.com"));
//    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createAdmin_shouldReturn409_whenEmailAlreadyExists() throws Exception {

        User existing = new User();
        existing.setName("Existing");
        existing.setEmail("admin@gmail.com");
        existing.setPassword("password");
        existing.setEnable(true);
        userRepository.save(existing);

        UserDto dto = UserDto.builder()
                .name("New Admin")
                .email("admin@gmail.com")
                .password("password123")
                .build();

        mockMvc.perform(post("/api/v1/admin/create-admin")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "USER")
    void createAdmin_shouldReturn403_whenNotAdmin() throws Exception {

        UserDto dto = UserDto.builder()
                .name("Admin User")
                .email("admin2@gmail.com")
                .password("password123")
                .build();

        mockMvc.perform(post("/api/v1/admin/create-admin")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void assignAdminRole_shouldReturn200() throws Exception {

        Role adminRole = roleRepository.findByName("ADMIN").get();

        User user = new User();
        user.setName("User");
        user.setEmail("user@gmail.com");
        user.setPassword("password");
        user.setEnable(true);
        userRepository.save(user);

        mockMvc.perform(post("/api/v1/admin/assign-admin/" + user.getId())
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("ADMIN role assigned successfully"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void assignAdminRole_shouldReturn404_whenUserNotFound() throws Exception {

        mockMvc.perform(post("/api/v1/admin/assign-admin/" + UUID.randomUUID())
                        .with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void assignAdminRole_shouldReturn409_whenAlreadyAdmin() throws Exception {

        Role adminRole = roleRepository.findByName("ADMIN").get();

        User user = new User();
        user.setName("Admin User");
        user.setEmail("admin@gmail.com");
        user.setPassword("password");
        user.setEnable(true);
        user.setRoles(Set.of(adminRole));
        userRepository.save(user);

        mockMvc.perform(post("/api/v1/admin/assign-admin/" + user.getId())
                        .with(csrf()))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "USER")
    void assignAdminRole_shouldReturn403_whenCallerNotAdmin() throws Exception {

        mockMvc.perform(post("/api/v1/admin/assign-admin/" + UUID.randomUUID())
                        .with(csrf()))
                .andExpect(status().isForbidden());
    }
}