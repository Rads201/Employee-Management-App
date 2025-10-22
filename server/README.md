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

### CredentialsResponseDto
Represents credentials when returning user data from the API. Password is omitted for security.
```javascript
{
    username: 'string',
    // password ommitted for security
}
```

### CredentialsRequestDto
Represents user login or registration credentials. Includes password because this is used for incoming requests.
```javascript
{
    username: 'string',
    password: 'string'      // Required for login/registration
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
    userState: 'UserStateDto'
}
```

### UserResponseDto
Represents the full user data returned from the API, including ID and state.
```javascript
{
    id: 'number',
    credentials: 'CredentialsDto',
    profile: 'ProfileDto'
    userState: 'UserStateDto'
    // TODO: Add TeamDto, CompanyDto and AnnouncementDto?
}
```

# Endpoint Documentation
Documentation of all endpoints and their functionality.

### `GET users`

Returns a list of all `User` objects in the database. Related objects such as teams, companies, and announcements will be added later if needed.Each UserResponseDto always contains `credentials`, `profile`, and `userState`.
#### Response
``` Java
['UserResponseDto']
```
