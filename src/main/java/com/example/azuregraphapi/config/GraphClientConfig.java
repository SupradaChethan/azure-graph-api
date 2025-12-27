package com.example.azuregraphapi.config;

import com.azure.identity.ClientSecretCredential;
import com.azure.identity.ClientSecretCredentialBuilder;
import com.example.azuregraphapi.properties.AzureAdProperties;
import com.microsoft.graph.serviceclient.GraphServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GraphClientConfig {

    private static final Logger log = LoggerFactory.getLogger(GraphClientConfig.class);

    private final AzureAdProperties azureAdProperties;

    public GraphClientConfig(AzureAdProperties azureAdProperties) {
        this.azureAdProperties = azureAdProperties;
    }

    @Bean
    public ClientSecretCredential clientSecretCredential() {
        log.info("Initializing ClientSecretCredential for tenant: {}", azureAdProperties.getTenantId());

        return new ClientSecretCredentialBuilder()
                .tenantId(azureAdProperties.getTenantId())
                .clientId(azureAdProperties.getClientId())
                .clientSecret(azureAdProperties.getClientSecret())
                .build();
    }

    @Bean
    public GraphServiceClient graphServiceClient(ClientSecretCredential credential) {
        log.info("Initializing GraphServiceClient");

        return new GraphServiceClient(credential, azureAdProperties.getGraphScope());
    }
}
