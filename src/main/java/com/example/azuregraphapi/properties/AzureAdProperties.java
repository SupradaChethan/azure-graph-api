package com.example.azuregraphapi.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "azure.activedirectory")
public class AzureAdProperties {
    private String tenantId;
    private String clientId;
    private String clientSecret;
    private String graphScope;

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public String getGraphScope() {
        return graphScope;
    }

    public void setGraphScope(String graphScope) {
        this.graphScope = graphScope;
    }
}
