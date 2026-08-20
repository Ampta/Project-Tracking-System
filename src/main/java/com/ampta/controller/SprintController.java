package com.ampta.controller;

import com.ampta.dto.ApiResponse;
import com.ampta.dto.SprintRequest;
import com.ampta.dto.SprintResponse;
import com.ampta.entity.Sprint;
import com.ampta.service.SprintService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sprints")
@RequiredArgsConstructor
@Slf4j
public class SprintController {

    private final SprintService sprintService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getSprintById(@PathVariable String id){
        log.info("REST request to get sprint details for ID: {}", id);
        SprintResponse response = sprintService.getSprintById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Sprint details retrieved successfully", response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateSprint(
            @PathVariable String id,
            @Valid @RequestBody SprintRequest request
    ){
        log.info("REST request to update sprint ID: {}", id);
        SprintResponse response = sprintService.updateSprint(id, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Sprint updated successfully", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSprintById(@PathVariable String id){
        log.info("REST request to delete sprint ID: {}", id);
        sprintService.deleteSprint(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Sprint deleted successfully", null));
    }

}
