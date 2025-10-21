package cooksystem.server.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class CredentialsDto {
    private String username;
    // TODO: Add encryption or hashing? If time allows
    private String password;
}
