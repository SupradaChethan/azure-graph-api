package com.example.azuregraphapi.service.impl;

import com.example.azuregraphapi.dto.ApplicationDTO;
import com.example.azuregraphapi.dto.GroupDTO;
import com.example.azuregraphapi.dto.UserDTO;
import com.example.azuregraphapi.exception.GraphApiException;
import com.example.azuregraphapi.exception.ResourceNotFoundException;
import com.example.azuregraphapi.service.GraphService;
import com.microsoft.graph.models.Application;
import com.microsoft.graph.models.ApplicationCollectionResponse;
import com.microsoft.graph.models.DirectoryObjectCollectionResponse;
import com.microsoft.graph.models.Group;
import com.microsoft.graph.models.GroupCollectionResponse;
import com.microsoft.graph.models.User;
import com.microsoft.graph.models.UserCollectionResponse;
import com.microsoft.graph.serviceclient.GraphServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GraphServiceImpl implements GraphService {

    private static final Logger log = LoggerFactory.getLogger(GraphServiceImpl.class);

    private final GraphServiceClient graphServiceClient;

    public GraphServiceImpl(GraphServiceClient graphServiceClient) {
        this.graphServiceClient = graphServiceClient;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        try {
            log.info("Fetching all users from Microsoft Graph");

            UserCollectionResponse users = graphServiceClient.users()
                    .get(requestConfig -> {
                        requestConfig.queryParameters.select = new String[] {
                            "id", "displayName", "mail", "userPrincipalName", "jobTitle"
                        };
                        requestConfig.queryParameters.top = 999;
                    });

            List<UserDTO> userDTOs = new ArrayList<>();
            if (users != null && users.getValue() != null) {
                userDTOs = users.getValue().stream()
                        .map(this::convertToUserDTO)
                        .collect(Collectors.toList());
            }

            log.info("Successfully fetched {} users", userDTOs.size());
            return userDTOs;

        } catch (Exception e) {
            log.error("Error fetching users: {}", e.getMessage(), e);
            throw new GraphApiException("Failed to fetch users from Microsoft Graph", e);
        }
    }

    @Override
    public UserDTO getUserById(String userId) {
        try {
            log.info("Fetching user with ID: {}", userId);

            User user = graphServiceClient.users()
                    .byUserId(userId)
                    .get(requestConfig -> {
                        requestConfig.queryParameters.select = new String[] {
                            "id", "displayName", "mail", "userPrincipalName", "jobTitle"
                        };
                    });

            if (user == null) {
                throw new ResourceNotFoundException("User not found with ID: " + userId);
            }

            return convertToUserDTO(user);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error fetching user {}: {}", userId, e.getMessage(), e);
            throw new GraphApiException("Failed to fetch user from Microsoft Graph", e);
        }
    }

    @Override
    public List<UserDTO> searchUsers(String searchTerm) {
        try {
            log.info("Searching users with term: {}", searchTerm);

            UserCollectionResponse users = graphServiceClient.users()
                    .get(requestConfig -> {
                        requestConfig.queryParameters.filter = String.format(
                            "startsWith(displayName,'%s') or startsWith(mail,'%s')",
                            searchTerm, searchTerm
                        );
                        requestConfig.queryParameters.select = new String[] {
                            "id", "displayName", "mail", "userPrincipalName", "jobTitle"
                        };
                    });

            List<UserDTO> userDTOs = new ArrayList<>();
            if (users != null && users.getValue() != null) {
                userDTOs = users.getValue().stream()
                        .map(this::convertToUserDTO)
                        .collect(Collectors.toList());
            }

            log.info("Found {} users matching '{}'", userDTOs.size(), searchTerm);
            return userDTOs;

        } catch (Exception e) {
            log.error("Error searching users: {}", e.getMessage(), e);
            throw new GraphApiException("Failed to search users", e);
        }
    }

    @Override
    public List<GroupDTO> getAllGroups() {
        try {
            log.info("Fetching all groups from Microsoft Graph");

            GroupCollectionResponse groups = graphServiceClient.groups()
                    .get(requestConfig -> {
                        requestConfig.queryParameters.select = new String[] {
                            "id", "displayName", "description", "mail", "groupTypes"
                        };
                        requestConfig.queryParameters.top = 999;
                    });

            List<GroupDTO> groupDTOs = new ArrayList<>();
            if (groups != null && groups.getValue() != null) {
                groupDTOs = groups.getValue().stream()
                        .map(this::convertToGroupDTO)
                        .collect(Collectors.toList());
            }

            log.info("Successfully fetched {} groups", groupDTOs.size());
            return groupDTOs;

        } catch (Exception e) {
            log.error("Error fetching groups: {}", e.getMessage(), e);
            throw new GraphApiException("Failed to fetch groups from Microsoft Graph", e);
        }
    }

    @Override
    public GroupDTO getGroupById(String groupId) {
        try {
            log.info("Fetching group with ID: {}", groupId);

            Group group = graphServiceClient.groups()
                    .byGroupId(groupId)
                    .get(requestConfig -> {
                        requestConfig.queryParameters.select = new String[] {
                            "id", "displayName", "description", "mail", "groupTypes"
                        };
                    });

            if (group == null) {
                throw new ResourceNotFoundException("Group not found with ID: " + groupId);
            }

            return convertToGroupDTO(group);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error fetching group {}: {}", groupId, e.getMessage(), e);
            throw new GraphApiException("Failed to fetch group from Microsoft Graph", e);
        }
    }

    @Override
    public List<UserDTO> getGroupMembers(String groupId) {
        try {
            log.info("Fetching members of group: {}", groupId);

            DirectoryObjectCollectionResponse members = graphServiceClient.groups()
                    .byGroupId(groupId)
                    .members()
                    .get();

            List<UserDTO> memberDTOs = new ArrayList<>();
            if (members != null && members.getValue() != null) {
                memberDTOs = members.getValue().stream()
                        .filter(obj -> obj instanceof User)
                        .map(obj -> convertToUserDTO((User) obj))
                        .collect(Collectors.toList());
            }

            log.info("Successfully fetched {} members for group {}", memberDTOs.size(), groupId);
            return memberDTOs;

        } catch (Exception e) {
            log.error("Error fetching group members: {}", e.getMessage(), e);
            throw new GraphApiException("Failed to fetch group members", e);
        }
    }

    @Override
    public List<ApplicationDTO> getAllApplications() {
        try {
            log.info("Fetching all applications from Microsoft Graph");

            ApplicationCollectionResponse applications = graphServiceClient.applications()
                    .get(requestConfig -> {
                        requestConfig.queryParameters.select = new String[] {
                            "id", "appId", "displayName", "description", "createdDateTime"
                        };
                        requestConfig.queryParameters.top = 999;
                    });

            List<ApplicationDTO> appDTOs = new ArrayList<>();
            if (applications != null && applications.getValue() != null) {
                appDTOs = applications.getValue().stream()
                        .map(this::convertToApplicationDTO)
                        .collect(Collectors.toList());
            }

            log.info("Successfully fetched {} applications", appDTOs.size());
            return appDTOs;

        } catch (Exception e) {
            log.error("Error fetching applications: {}", e.getMessage(), e);
            throw new GraphApiException("Failed to fetch applications from Microsoft Graph", e);
        }
    }

    @Override
    public ApplicationDTO getApplicationById(String applicationId) {
        try {
            log.info("Fetching application with ID: {}", applicationId);

            Application application = graphServiceClient.applications()
                    .byApplicationId(applicationId)
                    .get(requestConfig -> {
                        requestConfig.queryParameters.select = new String[] {
                            "id", "appId", "displayName", "description", "createdDateTime"
                        };
                    });

            if (application == null) {
                throw new ResourceNotFoundException("Application not found with ID: " + applicationId);
            }

            return convertToApplicationDTO(application);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error fetching application {}: {}", applicationId, e.getMessage(), e);
            throw new GraphApiException("Failed to fetch application from Microsoft Graph", e);
        }
    }

    // Helper methods for DTO conversion
    private UserDTO convertToUserDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setDisplayName(user.getDisplayName());
        dto.setEmail(user.getMail());
        dto.setUserPrincipalName(user.getUserPrincipalName());
        dto.setJobTitle(user.getJobTitle());
        return dto;
    }

    private GroupDTO convertToGroupDTO(Group group) {
        GroupDTO dto = new GroupDTO();
        dto.setId(group.getId());
        dto.setDisplayName(group.getDisplayName());
        dto.setDescription(group.getDescription());
        dto.setMail(group.getMail());
        dto.setGroupTypes(group.getGroupTypes());
        return dto;
    }

    private ApplicationDTO convertToApplicationDTO(Application app) {
        ApplicationDTO dto = new ApplicationDTO();
        dto.setId(app.getId());
        dto.setAppId(app.getAppId());
        dto.setDisplayName(app.getDisplayName());
        dto.setDescription(app.getDescription());
        dto.setCreatedDateTime(app.getCreatedDateTime());
        return dto;
    }
}
