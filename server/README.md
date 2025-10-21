## Data Transfer Objects
**Note**: All the `value` properties are currently optional, to be enforced later.

### CredentialsDto
```javascript
{ // CredentialsDto
  username: 'string',
  password: 'string'
}
```

### ProfileDto
```javascript
{ // ProfileDto
  first: 'string',
  last: 'string',
  email: 'string',
  phone: 'string'
}
```

### UserRequestDto
```javascript
{ // UserRequestDto
  credentials: 'CredentialsDto',
  profile: 'ProfileDto'
}
```