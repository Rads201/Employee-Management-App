package cooksystem.server.services.Implementations;

import cooksystem.server.dtos.*;
import cooksystem.server.entities.User;
import cooksystem.server.exceptions.AuthenticationException;
import cooksystem.server.exceptions.NotFoundException;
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
     * Returns a user by id (only for admins).
     */
    @Override
    public UserResponseDto getUser(Long id, Long userId) {
        findAdminUser(userId); // Validate requesting user is admin
        User targetUser = findUser(id);
        return userMapper.entityToDto(targetUser);
    }

    /**
     * Returns a list of all users (only for admins).
     */
    @Override
    public List<UserResponseDto> getAllUsers(Long userId) {
        findAdminUser(userId); // Validate requesting user is admin
        return userMapper.entitiesToDtos(userRepository.findAll());
    }

    /**
     * Finds a user by ID or throws a NotFoundException.
     * id the ID of the user to find
     * the User entity if found
     */
    private User findUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "Target user not found",
                        "USER_NOT_FOUND",
                        "The user with the given id does not exist"
                ));
    }

    /**
     * Helper method: finds the requesting user by ID and ensures they are an admin.
     * userId the ID of the requesting user (from session)
     */
    private void findAdminUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AuthenticationException(
                        "User not found",
                        "USER_NOT_FOUND",
                        "The requesting user does not exist"
                ));

        if (!user.getUserState().isAdmin()) {
            throw new AuthenticationException(
                    "Access denied",
                    "NOT_ADMIN",
                    "Only admins can perform this action"
            );
        }

        // TODO: return the user?
    }
}
