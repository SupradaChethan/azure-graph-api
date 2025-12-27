package com.example.azuregraphapi.controller;

import com.example.azuregraphapi.dto.GroupDTO;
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
@RequestMapping("/api/groups")
@Tag(name = "Groups", description = "Group management operations for Azure Entra")
public class GroupController {

    private static final Logger log = LoggerFactory.getLogger(GroupController.class);

    private final GraphService graphService;

    public GroupController(GraphService graphService) {
        this.graphService = graphService;
    }

    @Operation(summary = "Get all groups", description = "Retrieve all groups from Azure Entra directory")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved groups"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public ResponseEntity<List<GroupDTO>> getAllGroups() {
        log.info("GET /api/groups - Fetch all groups");
        List<GroupDTO> groups = graphService.getAllGroups();
        return ResponseEntity.ok(groups);
    }

    @Operation(summary = "Get group by ID", description = "Retrieve a specific group by its unique identifier")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved group"),
        @ApiResponse(responseCode = "404", description = "Group not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{groupId}")
    public ResponseEntity<GroupDTO> getGroupById(
            @Parameter(description = "Group ID", required = true) @PathVariable String groupId) {
        log.info("GET /api/groups/{} - Fetch group by ID", groupId);
        GroupDTO group = graphService.getGroupById(groupId);
        return ResponseEntity.ok(group);
    }

    @Operation(summary = "Get group members", description = "Retrieve all members of a specific group")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved group members"),
        @ApiResponse(responseCode = "404", description = "Group not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{groupId}/members")
    public ResponseEntity<List<UserDTO>> getGroupMembers(
            @Parameter(description = "Group ID", required = true) @PathVariable String groupId) {
        log.info("GET /api/groups/{}/members - Fetch group members", groupId);
        List<UserDTO> members = graphService.getGroupMembers(groupId);
        return ResponseEntity.ok(members);
    }
}
