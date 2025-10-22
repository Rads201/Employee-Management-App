package cooksystem.server.controllers;

import cooksystem.server.dtos.*;
import cooksystem.server.exceptions.AuthenticationException;
import cooksystem.server.services.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    /**
     * GET /users
     * Returns all users (admin only).
     * Controller validates that user is logged in via session.
     * Service handles admin check and business logic.
     */
    @GetMapping
    public List<UserResponseDto> getAllUsers(HttpSession httpSession){
        // Validate session: check if user is logged in
        Long userId = (Long) httpSession.getAttribute("userId");

        if (userId == null) {
            throw new AuthenticationException(
                    "Not logged in",
                    "UNAUTHORIZED",
                    "You must log in first"
            );
        }

        return userService.getAllUsers(userId);
    }
}
