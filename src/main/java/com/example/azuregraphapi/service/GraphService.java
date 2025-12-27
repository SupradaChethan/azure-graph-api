package com.example.azuregraphapi.service;

import com.example.azuregraphapi.dto.ApplicationDTO;
import com.example.azuregraphapi.dto.GroupDTO;
import com.example.azuregraphapi.dto.UserDTO;

import java.util.List;

public interface GraphService {

    // User operations
    List<UserDTO> getAllUsers();
    UserDTO getUserById(String userId);
    List<UserDTO> searchUsers(String searchTerm);

    // Group operations
    List<GroupDTO> getAllGroups();
    GroupDTO getGroupById(String groupId);
    List<UserDTO> getGroupMembers(String groupId);

    // Application operations
    List<ApplicationDTO> getAllApplications();
    ApplicationDTO getApplicationById(String applicationId);
}
