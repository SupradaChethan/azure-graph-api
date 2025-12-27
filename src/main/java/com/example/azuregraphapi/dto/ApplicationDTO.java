package com.example.azuregraphapi.dto;

import java.time.OffsetDateTime;

public class ApplicationDTO {
    private String id;
    private String appId;
    private String displayName;
    private String description;
    private OffsetDateTime createdDateTime;

    public ApplicationDTO() {
    }

    public ApplicationDTO(String id, String appId, String displayName, String description, OffsetDateTime createdDateTime) {
        this.id = id;
        this.appId = appId;
        this.displayName = displayName;
        this.description = description;
        this.createdDateTime = createdDateTime;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public OffsetDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(OffsetDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }
}
