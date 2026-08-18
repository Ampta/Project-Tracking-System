package com.ampta.controller;

import com.ampta.dto.RoleRequest;
import com.ampta.dto.RoleResponse;
import com.ampta.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/roles")
@Slf4j
public class RoleController {
    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<?> createRole(@Valid @RequestBody RoleRequest request){
        log.info("REST request to create Role: {}", request.getRoleName());
        RoleResponse response = roleService.createRole(request);

        return ResponseEntity.ok(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoleById(@PathVariable UUID id){
        log.info("Rest request to get Role by ID: {}", id);
        RoleResponse response = roleService.getRoleById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<?> getAllRoles(){
        log.info("Rest request to get all Roles");
        List<RoleResponse> responses = roleService.getAllRoles();

        return ResponseEntity.ok(responses);
    }

}
