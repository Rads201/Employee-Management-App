package cooksystem.server.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserResponseDto {
    private Long id;
    private CredentialsDto credentials;
    private ProfileDto profile;
    private UserStateDto state;
    // TODO: Add TeamDto and CompanyDto?
}
