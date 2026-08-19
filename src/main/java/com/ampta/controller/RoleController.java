package com.ampta.controller;

import com.ampta.dto.ApiResponse;
import com.ampta.dto.RoleRequest;
import com.ampta.dto.RoleResponse;
import com.ampta.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/roles")
@Slf4j
public class RoleController {
    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> createRole(@Valid @RequestBody RoleRequest request){
        log.info("REST request to create Role: {}", request.getRoleName());
        RoleResponse response = roleService.createRole(request);

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Role created successfully", response), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getRoleById(@PathVariable String id){
        log.info("Rest request to get Role by ID: {}", id);
        RoleResponse response = roleService.getRoleById(id);

        return ResponseEntity.ok(new ApiResponse<>(true, "Role retrieved successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllRoles(){
        log.info("Rest request to get all Roles");
        List<RoleResponse> response = roleService.getAllRoles();

        return ResponseEntity.ok(new ApiResponse<>(true, "Role retrieved successfully", response));
    }

}
