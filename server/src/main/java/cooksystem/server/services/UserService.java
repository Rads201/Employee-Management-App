package cooksystem.server.services;

import cooksystem.server.dtos.*;

import java.util.List;

public interface UserService {
    List<UserResponseDto> getAllUsers(Long userId);
}
