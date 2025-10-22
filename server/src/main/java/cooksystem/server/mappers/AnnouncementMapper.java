package cooksystem.server.mappers;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface AnnouncementMapper {

}
