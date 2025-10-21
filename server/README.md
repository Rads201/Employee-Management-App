## Data Transfer Objects
**Note**: All the `value` properties are currently optional, to be enforced later.

### CredentialsDto
```javascript
{
    username: 'string',
}
```

### ProfileDto
```javascript
{
    first: 'string',
    last: 'string',
    email: 'string',
    phone: 'string'
}
```

### UserStateDto
```javascript
{
    active: 'boolean',
    admin: 'boolean',
    status: 'PENDING | JOINED'
}
```

### UserRequestDto
```javascript
{
    credentials: 'CredentialsDto',
    profile: 'ProfileDto'
}
```

### UserResponseDto
```javascript
{
    id: 'number',
    credentials: 'CredentialsDto',
    profile: 'ProfileDto'
    state: 'UserStateDto'
}
```