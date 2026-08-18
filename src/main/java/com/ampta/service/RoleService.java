package com.ampta.service;

import com.ampta.dto.RoleRequest;
import com.ampta.dto.RoleResponse;

import java.util.List;
import java.util.UUID;

public interface RoleService {
    RoleResponse createRole(RoleRequest request);
    List<RoleResponse> getAllRoles();
    RoleResponse getRoleById(UUID roleId);
}
