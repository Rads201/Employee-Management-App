package cooksystem.server.mappers;

import cooksystem.server.dtos.CredentialsDto;
import cooksystem.server.entities.embaddables.Credentials;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CredentialsMapper {
    CredentialsDto entityToDto(Credentials credentials);
    Credentials dtoToEntity(CredentialsDto credentialsDto);
}
