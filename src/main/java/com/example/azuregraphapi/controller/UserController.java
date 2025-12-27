package com.example.azuregraphapi.controller;

import com.example.azuregraphapi.dto.UserDTO;
import com.example.azuregraphapi.service.GraphService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "User management operations for Azure Entra")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final GraphService graphService;

    public UserController(GraphService graphService) {
        this.graphService = graphService;
    }

    @Operation(summary = "Get all users", description = "Retrieve all users from Azure Entra directory")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved users"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        log.info("GET /api/users - Fetch all users");
        List<UserDTO> users = graphService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @Operation(summary = "Get user by ID", description = "Retrieve a specific user by their unique identifier")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved user"),
        @ApiResponse(responseCode = "404", description = "User not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getUserById(
            @Parameter(description = "User ID", required = true) @PathVariable String userId) {
        log.info("GET /api/users/{} - Fetch user by ID", userId);
        UserDTO user = graphService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @Operation(summary = "Search users", description = "Search users by display name or email address")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved matching users"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/search")
    public ResponseEntity<List<UserDTO>> searchUsers(
            @Parameter(description = "Search term to match against display name or email", required = true)
            @RequestParam String q) {
        log.info("GET /api/users/search?q={} - Search users", q);
        List<UserDTO> users = graphService.searchUsers(q);
        return ResponseEntity.ok(users);
    }
}
