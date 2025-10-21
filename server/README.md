# Data Transfer Objects (DTOs)
**Note**: All the `value` properties are currently optional, to be enforced later.

### ErrorResponseDto
Represents a standardized error response returned by the API when an exception occurs.
```javascript
{
    status: 'number',       // HTTP status code, e.g. 400
    errorCode: 'string',    // Custom error code, e.g. "BAD_REQUEST"
    details: 'string'       // Detailed error description
}
```

### CredentialsDto
Represents user login credentials. Password is omitted in this DTO for security reasons.
```javascript
{
    username: 'string',
    // password ommitted for security
}
```

### ProfileDto
Contains the personal information of a user.
```javascript
{
    first: 'string',
    last: 'string',
    email: 'string',
    phone: 'string'
}
```

### UserStateDto
Represents the current state of a user account, including activity and administrative flags.
```javascript
{
    active: 'boolean',
    admin: 'boolean',
    status: 'PENDING | JOINED' // enum string
}
```

### UserRequestDto
Used when creating or updating a user; contains credentials and profile information.
```javascript
{
    credentials: 'CredentialsDto',
    profile: 'ProfileDto'
}
```

### UserResponseDto
Represents the full user data returned from the API, including ID and state.
```javascript
{
    id: 'number',
    credentials: 'CredentialsDto',
    profile: 'ProfileDto'
    state: 'UserStateDto'
    // TODO: Add TeamDto, CompanyDto and AnnouncementDto?
}
```