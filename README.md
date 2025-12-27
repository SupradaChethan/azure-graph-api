# Azure Graph API - Spring Boot Application

A Spring Boot application that integrates with Microsoft Graph API to fetch Azure Entra (formerly Azure AD) details including users, groups, and applications using client credentials authentication.

## Technology Stack

- **Spring Boot**: 3.4.1
- **Java**: 17
- **Microsoft Graph SDK**: 6.59.0
- **Azure Identity**: 1.18.1
- **SpringDoc OpenAPI**: 2.7.0 (Swagger UI)
- **Build Tool**: Maven
- **Authentication**: Client Credentials Flow (App-only access)

## Prerequisites

Before running this application, ensure you have:

1. **Java 17** or higher installed
2. **Maven 3.6+** installed
3. **Azure App Registration** with the following:
   - Application (client) ID
   - Directory (tenant) ID
   - Client secret
   - Required API permissions (see below)

## Azure App Registration Setup

### Required API Permissions

Your Azure App Registration must have the following **Application permissions** (not delegated):

- `User.Read.All` - Read all users' full profiles
- `Group.Read.All` - Read all groups
- `Application.Read.All` - Read applications

### Steps to Configure:

1. Go to [Azure Portal](https://portal.azure.com)
2. Navigate to **Azure Active Directory** > **App registrations**
3. Select your app registration (or create a new one)
4. Go to **API permissions** > **Add a permission** > **Microsoft Graph** > **Application permissions**
5. Add the required permissions listed above
6. Click **Grant admin consent** (requires admin privileges)
7. Go to **Certificates & secrets** > **New client secret**
8. Copy the client secret value (you won't be able to see it again)
9. Note down your **Application (client) ID** and **Directory (tenant) ID** from the Overview page

## Environment Configuration

Set the following environment variables before running the application:

```bash
export AZURE_TENANT_ID=your-tenant-id
export AZURE_CLIENT_ID=your-client-id
export AZURE_CLIENT_SECRET=your-client-secret
```

Or create a `.env` file in the project root (already in .gitignore):

```
AZURE_TENANT_ID=your-tenant-id
AZURE_CLIENT_ID=your-client-id
AZURE_CLIENT_SECRET=your-client-secret
```

## Building the Application

```bash
mvn clean install
```

## Running the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080` with the context path `/azure-graph`

### Accessing the Application

- **Base URL**: `http://localhost:8080/azure-graph`
- **Swagger UI**: `http://localhost:8080/azure-graph/swagger-ui.html`
- **OpenAPI Docs**: `http://localhost:8080/azure-graph/api-docs`
- **Health Check**: `http://localhost:8080/azure-graph/actuator/health`

## Swagger UI / API Documentation

The application includes interactive API documentation using Swagger UI. You can explore and test all API endpoints through the Swagger interface:

**URL**: `http://localhost:8080/azure-graph/swagger-ui.html`

Features:
- Interactive API documentation
- Try out API endpoints directly from the browser
- View request/response models
- See all available endpoints organized by tags (Users, Groups, Applications)

## API Endpoints

**Note**: All endpoints are prefixed with the context path `/azure-graph`

### User Endpoints

#### Get All Users
```bash
GET /api/users
```

Example:
```bash
curl http://localhost:8080/azure-graph/api/users
```

Response:
```json
[
  {
    "id": "user-id",
    "displayName": "John Doe",
    "email": "john.doe@example.com",
    "userPrincipalName": "john.doe@example.com",
    "jobTitle": "Software Engineer"
  }
]
```

#### Get User by ID
```bash
GET /api/users/{userId}
```

Example:
```bash
curl http://localhost:8080/azure-graph/api/users/{user-id}
```

#### Search Users
```bash
GET /api/users/search?q={searchTerm}
```

Example:
```bash
curl "http://localhost:8080/azure-graph/api/users/search?q=john"
```

### Group Endpoints

#### Get All Groups
```bash
GET /api/groups
```

Example:
```bash
curl http://localhost:8080/azure-graph/api/groups
```

Response:
```json
[
  {
    "id": "group-id",
    "displayName": "Engineering Team",
    "description": "All engineers",
    "mail": "engineering@example.com",
    "groupTypes": ["Unified"]
  }
]
```

#### Get Group by ID
```bash
GET /api/groups/{groupId}
```

Example:
```bash
curl http://localhost:8080/azure-graph/api/groups/{group-id}
```

#### Get Group Members
```bash
GET /api/groups/{groupId}/members
```

Example:
```bash
curl http://localhost:8080/azure-graph/api/groups/{group-id}/members
```

### Application Endpoints

#### Get All Applications
```bash
GET /api/applications
```

Example:
```bash
curl http://localhost:8080/azure-graph/api/applications
```

Response:
```json
[
  {
    "id": "app-object-id",
    "appId": "app-client-id",
    "displayName": "My Application",
    "description": "Application description",
    "createdDateTime": "2024-01-01T00:00:00Z"
  }
]
```

#### Get Application by ID
```bash
GET /api/applications/{applicationId}
```

Example:
```bash
curl http://localhost:8080/azure-graph/api/applications/{app-id}
```

## Health Check

Spring Boot Actuator provides health endpoints:

```bash
# Check application health
curl http://localhost:8080/azure-graph/actuator/health

# Get application info
curl http://localhost:8080/azure-graph/actuator/info
```

## Project Structure

```
azure-graph-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/azuregraphapi/
│   │   │       ├── AzureGraphApiApplication.java
│   │   │       ├── config/
│   │   │       │   └── GraphClientConfig.java
│   │   │       ├── controller/
│   │   │       │   ├── UserController.java
│   │   │       │   ├── GroupController.java
│   │   │       │   └── ApplicationController.java
│   │   │       ├── service/
│   │   │       │   ├── GraphService.java
│   │   │       │   └── impl/
│   │   │       │       └── GraphServiceImpl.java
│   │   │       ├── dto/
│   │   │       │   ├── UserDTO.java
│   │   │       │   ├── GroupDTO.java
│   │   │       │   ├── ApplicationDTO.java
│   │   │       │   └── ErrorResponse.java
│   │   │       ├── exception/
│   │   │       │   ├── GraphApiException.java
│   │   │       │   ├── ResourceNotFoundException.java
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       └── properties/
│   │   │           └── AzureAdProperties.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
├── pom.xml
├── .gitignore
└── README.md
```

## Error Handling

The application includes comprehensive error handling:

- **404 Not Found**: When a specific user, group, or application is not found
- **500 Internal Server Error**: When there's an error communicating with Microsoft Graph API

Error Response Format:
```json
{
  "timestamp": "2024-01-01T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "User not found with ID: xyz",
  "path": "/api/users/xyz"
}
```

## Security Best Practices

1. **Never commit credentials** - Use environment variables for all sensitive data
2. **Principle of least privilege** - Only grant required API permissions
3. **Rotate secrets regularly** - Update client secrets periodically
4. **Use HTTPS in production** - Enable SSL/TLS for production deployments
5. **Monitor API usage** - Keep track of Graph API throttling limits

## Logging

The application uses SLF4J with Logback for logging. Log levels can be adjusted in `application.properties`:

- Application logs: `DEBUG` (development), `INFO` (production)
- Microsoft Graph SDK: `DEBUG` (to see API calls)
- Azure Identity: `DEBUG` (to see authentication flow)

## Troubleshooting

### Authentication Errors

If you see authentication errors:
1. Verify your client ID, tenant ID, and client secret are correct
2. Ensure admin consent has been granted for API permissions
3. Check that the client secret hasn't expired

### Permission Errors

If you see permission denied errors:
1. Verify the required API permissions are added to your app registration
2. Ensure admin consent has been granted
3. Wait a few minutes after granting consent for changes to propagate

### Rate Limiting

Microsoft Graph API has throttling limits. If you encounter rate limiting:
1. Implement retry logic with exponential backoff
2. Cache frequently accessed data
3. Use batch requests where possible

## Development

### Running Tests

```bash
mvn test
```

### Building for Production

```bash
mvn clean package
java -jar target/azure-graph-api-1.0.0.jar
```

## License

This project is provided as-is for educational and development purposes.

## Support

For issues related to:
- **Microsoft Graph API**: See [Microsoft Graph Documentation](https://learn.microsoft.com/en-us/graph/)
- **Azure Identity**: See [Azure Identity Documentation](https://learn.microsoft.com/en-us/java/api/overview/azure/identity-readme)
- **Spring Boot**: See [Spring Boot Documentation](https://spring.io/projects/spring-boot)
