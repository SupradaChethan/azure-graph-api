package com.example.azuregraphapi.dto;

public class UserDTO {
    private String id;
    private String displayName;
    private String email;
    private String userPrincipalName;
    private String jobTitle;

    public UserDTO() {
    }

    public UserDTO(String id, String displayName, String email, String userPrincipalName, String jobTitle) {
        this.id = id;
        this.displayName = displayName;
        this.email = email;
        this.userPrincipalName = userPrincipalName;
        this.jobTitle = jobTitle;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserPrincipalName() {
        return userPrincipalName;
    }

    public void setUserPrincipalName(String userPrincipalName) {
        this.userPrincipalName = userPrincipalName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }
}
