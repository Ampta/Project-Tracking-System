package com.ampta.service;

import com.ampta.config.ModelMapperConfig;
import com.ampta.dto.UserRequest;
import com.ampta.dto.UserResponse;
import com.ampta.entity.Role;
import com.ampta.entity.User;
import com.ampta.repository.RoleRepository;
import com.ampta.repository.UserRepository;
import com.ampta.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Spy
    private ModelMapper modelMapper = new ModelMapperConfig().modelMapper();

    @InjectMocks
    private UserServiceImpl userService;

    private Role mockRole;

    @BeforeEach
    void setUp() {
        mockRole = new Role();
        mockRole.setRoleId(UUID.randomUUID().toString());
        mockRole.setRoleName("ROLE_ADMIN");
        mockRole.setCreatedAt(LocalDateTime.now());
        mockRole.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    void testCreateUserWithRoleId_Success() {
        UserRequest request = new UserRequest();
        request.setUsername("testuser");
        request.setEmail("test@example.com");
        request.setPassword("password123");
        request.setRoleId(mockRole.getRoleId());
        request.setProfileData(java.util.Map.of("name", "Shivam Gupta", "address", "Vashi"));

        when(userRepository.existsByUsername("testuser")).thenReturn(false);
        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(roleRepository.findById(mockRole.getRoleId())).thenReturn(Optional.of(mockRole));

        when(userRepository.saveAndFlush(any(User.class))).thenAnswer(invocation -> {
            User userToSave = invocation.getArgument(0);
            userToSave.setUserId(UUID.randomUUID().toString());
            userToSave.setCreatedAt(LocalDateTime.now());
            userToSave.setUpdatedAt(LocalDateTime.now());
            return userToSave;
        });

        UserResponse response = userService.createUser(request);

        assertNotNull(response);
        assertEquals("testuser", response.getUsername());
        assertEquals("test@example.com", response.getEmail());
        assertNotNull(response.getRole());
        assertEquals(mockRole.getRoleName(), response.getRole().getRoleName());
        assertNotNull(response.getCreatedAt());

        verify(userRepository, times(1)).saveAndFlush(any(User.class));
    }
}
