package com.example.azuregraphapi.controller;

import com.example.azuregraphapi.dto.ApplicationDTO;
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
@RequestMapping("/api/applications")
@Tag(name = "Applications", description = "Application registration management for Azure Entra")
public class ApplicationController {

    private static final Logger log = LoggerFactory.getLogger(ApplicationController.class);

    private final GraphService graphService;

    public ApplicationController(GraphService graphService) {
        this.graphService = graphService;
    }

    @Operation(summary = "Get all applications", description = "Retrieve all application registrations from Azure Entra directory")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved applications"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public ResponseEntity<List<ApplicationDTO>> getAllApplications() {
        log.info("GET /api/applications - Fetch all applications");
        List<ApplicationDTO> applications = graphService.getAllApplications();
        return ResponseEntity.ok(applications);
    }

    @Operation(summary = "Get application by ID", description = "Retrieve a specific application registration by its unique identifier")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved application"),
        @ApiResponse(responseCode = "404", description = "Application not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{applicationId}")
    public ResponseEntity<ApplicationDTO> getApplicationById(
            @Parameter(description = "Application ID", required = true) @PathVariable String applicationId) {
        log.info("GET /api/applications/{} - Fetch application by ID", applicationId);
        ApplicationDTO application = graphService.getApplicationById(applicationId);
        return ResponseEntity.ok(application);
    }
}
