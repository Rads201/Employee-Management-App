## Data Transfer Objects

### CredentialsDto
A user's credentials. Mostly used for validation and authentication during operations specific to a user. Passwords are plain text.
```javascript
{ // CredentialsDto
  username: 'string',
  password: 'string'
}
```