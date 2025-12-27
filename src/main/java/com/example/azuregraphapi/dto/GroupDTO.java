package com.example.azuregraphapi.dto;

import java.util.List;

public class GroupDTO {
    private String id;
    private String displayName;
    private String description;
    private String mail;
    private List<String> groupTypes;

    public GroupDTO() {
    }

    public GroupDTO(String id, String displayName, String description, String mail, List<String> groupTypes) {
        this.id = id;
        this.displayName = displayName;
        this.description = description;
        this.mail = mail;
        this.groupTypes = groupTypes;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public List<String> getGroupTypes() {
        return groupTypes;
    }

    public void setGroupTypes(List<String> groupTypes) {
        this.groupTypes = groupTypes;
    }
}
