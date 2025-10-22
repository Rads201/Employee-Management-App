package cooksystem.server.services;

import cooksystem.server.dtos.*;

import java.util.List;

public interface UserService {
    UserResponseDto getUser(Long id, Long userId);
    List<UserResponseDto> getAllUsers(Long userId);
}
