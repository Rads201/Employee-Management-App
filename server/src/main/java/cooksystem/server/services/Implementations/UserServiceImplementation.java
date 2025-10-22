package cooksystem.server.services.Implementations;

import cooksystem.server.dtos.UserResponseDto;
import cooksystem.server.mappers.UserMapper;
import cooksystem.server.repositories.UserRepository;
import cooksystem.server.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userMapper.entitiesToDtos(userRepository.findAll());
    }
}
