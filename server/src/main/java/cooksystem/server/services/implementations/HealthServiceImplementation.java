package cooksystem.server.services.implementations;

import cooksystem.server.services.HealthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HealthServiceImplementation implements HealthService {
    @Override
    public String checkHealth() {
        return "Server is running!";
    }
}
