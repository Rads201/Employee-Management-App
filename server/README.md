## Data Transfer Objects
Note: All the `value` properties are currently optional, to be changed later.

### CredentialsDto
A user's credentials. Mostly used for validation and authentication during operations specific to a user. Passwords are plain text. 
```javascript
{ // CredentialsDto
  username?: 'string',
  password?: 'string'
}
```

### ProfileDto
A user's profile information.
```javascript
{ // ProfileDto
  first?: 'string',
  last?: 'string',
  email?: 'string',
  phone?: 'string'
}
```