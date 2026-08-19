package com.ampta.service.impl;

import com.ampta.dto.RoleRequest;
import com.ampta.dto.RoleResponse;
import com.ampta.entity.Role;
import com.ampta.exception.ResourceAlreadyExistsException;
import com.ampta.exception.ResourceNotFoundException;
import com.ampta.repository.RoleRepository;
import com.ampta.service.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public RoleResponse createRole(RoleRequest request) {
        if (roleRepository.existsByRoleName(request.getRoleName())) {
            throw new ResourceAlreadyExistsException("Role already exists with name: " + request.getRoleName());
        }

        Role role = modelMapper.map(request, Role.class);
        Role savedRole = roleRepository.saveAndFlush(role);

        log.info("Created role: {} (ID: {})", savedRole.getRoleName(), savedRole.getRoleId());
        return modelMapper.map(savedRole, RoleResponse.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAll()
                .stream()
                .map(role -> modelMapper.map(role, RoleResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RoleResponse getRoleById(String roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + roleId));

        return modelMapper.map(role, RoleResponse.class);
    }
}
