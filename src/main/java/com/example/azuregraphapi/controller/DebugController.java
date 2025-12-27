package com.example.azuregraphapi.controller;

import com.azure.identity.ClientSecretCredential;
import com.example.azuregraphapi.properties.AzureAdProperties;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/debug")
@Tag(name = "Debug", description = "Debug endpoints for troubleshooting")
public class DebugController {

    private static final Logger log = LoggerFactory.getLogger(DebugController.class);

    private final AzureAdProperties azureAdProperties;
    private final ClientSecretCredential credential;

    public DebugController(AzureAdProperties azureAdProperties, ClientSecretCredential credential) {
        this.azureAdProperties = azureAdProperties;
        this.credential = credential;
    }

    @Operation(summary = "Test Graph API Call",
               description = "Test calling Microsoft Graph API to diagnose permission issues")
    @GetMapping("/test-graph")
    public ResponseEntity<Map<String, Object>> testGraphApi() {
        Map<String, Object> result = new HashMap<>();

        try {
            // Try to call Graph API
            com.microsoft.graph.serviceclient.GraphServiceClient graphClient =
                new com.microsoft.graph.serviceclient.GraphServiceClient(credential, azureAdProperties.getGraphScope());

            result.put("status", "Attempting to call Microsoft Graph API...");

            try {
                var users = graphClient.users()
                    .get(requestConfig -> {
                        requestConfig.queryParameters.top = 1;
                    });

                result.put("graphApiCall", "SUCCESS");
                result.put("usersReturned", users != null && users.getValue() != null ? users.getValue().size() : 0);
                result.put("message", "Microsoft Graph API call succeeded! Your permissions are configured correctly.");

            } catch (Exception graphError) {
                result.put("graphApiCall", "FAILED");
                result.put("errorMessage", graphError.getMessage());
                result.put("errorType", graphError.getClass().getSimpleName());

                // Get more details from the error
                if (graphError.getCause() != null) {
                    result.put("causeMessage", graphError.getCause().getMessage());
                    result.put("causeType", graphError.getCause().getClass().getSimpleName());
                }

                result.put("diagnosis", "The token is valid but lacks required permissions. Please verify:");
                result.put("step1", "API Permissions shows 'User.Read.All' (Application type, not Delegated)");
                result.put("step2", "Admin consent is granted (green checkmark in Status column)");
                result.put("step3", "Wait 5 minutes after granting consent, then restart the app");

                log.error("Graph API call failed", graphError);
            }

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            result.put("error", e.getMessage());
            log.error("Test failed", e);
            return ResponseEntity.internalServerError().body(result);
        }
    }

    @Operation(summary = "Check Azure AD Configuration",
               description = "Verify Azure AD configuration and test token acquisition")
    @GetMapping("/config")
    public ResponseEntity<Map<String, String>> checkConfig() {
        Map<String, String> config = new HashMap<>();

        try {
            // Show configuration (sanitized)
            config.put("tenantId", azureAdProperties.getTenantId());
            config.put("clientId", azureAdProperties.getClientId());
            config.put("clientSecretConfigured", azureAdProperties.getClientSecret() != null && !azureAdProperties.getClientSecret().isEmpty() ? "Yes" : "No");
            config.put("graphScope", azureAdProperties.getGraphScope());

            // Try to get a token
            try {
                var token = credential.getToken(new com.azure.core.credential.TokenRequestContext()
                    .addScopes(azureAdProperties.getGraphScope()))
                    .block();

                if (token != null) {
                    config.put("tokenAcquisition", "SUCCESS");
                    config.put("tokenExpiry", token.getExpiresAt().toString());

                    // Decode the token to see the scopes (simplified check)
                    String tokenValue = token.getToken();
                    if (tokenValue != null) {
                        // Token is base64 encoded JWT, we'll just confirm we got one
                        config.put("tokenReceived", "Yes (length: " + tokenValue.length() + ")");
                    }
                } else {
                    config.put("tokenAcquisition", "FAILED - Token is null");
                }
            } catch (Exception e) {
                config.put("tokenAcquisition", "FAILED");
                config.put("tokenError", e.getMessage());
                log.error("Token acquisition failed", e);
            }

            return ResponseEntity.ok(config);

        } catch (Exception e) {
            config.put("error", e.getMessage());
            log.error("Configuration check failed", e);
            return ResponseEntity.internalServerError().body(config);
        }
    }
}
