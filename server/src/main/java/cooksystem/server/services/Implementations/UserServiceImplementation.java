package cooksystem.server.services.Implementations;

import cooksystem.server.dtos.*;
import cooksystem.server.entities.User;
import cooksystem.server.exceptions.AuthenticationException;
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

    /**
     * Returns a list of all users (only for admins).
     */
    @Override
    public List<UserResponseDto> getAllUsers(Long userId) {
        // Find requesting user
        User requestingUser = userRepository.findById(userId)
                .orElseThrow(() -> new AuthenticationException(
                        "User not found",
                        "USER_NOT_FOUND",
                        "The requesting user does not exist"
                ));

        // Check if requesting user is admin
        if (!isAdmin(requestingUser)) {
            throw new AuthenticationException(
                    "Access denied",
                    "NOT_ADMIN",
                    "Only admins can perform this action"
            );
        }

        return userMapper.entitiesToDtos(userRepository.findAll());
    }

    /**
     * Helper method: checks if user is admin.
     */
    private boolean isAdmin(User user) {
        return user != null && user.getUserState().isAdmin();
    }
}
