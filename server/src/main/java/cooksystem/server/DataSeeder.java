package cooksystem.server;

import cooksystem.server.entities.User;
import cooksystem.server.entities.embaddables.Credentials;
import cooksystem.server.entities.embaddables.Profile;
import cooksystem.server.entities.embaddables.UserState;
import cooksystem.server.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        User richard = new User();
        richard.setCredentials(new Credentials("richardmaliyetu", "password1"));
        richard.setProfile(new Profile("Richard", "Maliyetu", "richard.maliyetu@example.com", "5555555555"));
        UserState richardState = new UserState();
        richardState.setAdmin(true);
        richardState.setStatus(UserState.Status.JOINED);
        richard.setUserState(richardState);

        User orson = new User();
        orson.setCredentials(new Credentials("orsonjiang", "password2"));
        orson.setProfile(new Profile("Orson", "Jiang", "orson.jiang@example.com", "6666666666"));
        // default userState applies (active=false, admin=false, status=PENDING)

        User randy = new User();
        randy.setCredentials(new Credentials("randyli", "password3"));
        randy.setProfile(new Profile("Randy", "Li", "randy.li@example.com", "7777777777"));
        UserState randyState = new UserState();
        randyState.setStatus(UserState.Status.JOINED); // override status
        randy.setUserState(randyState);

        // Save all at once
        userRepository.saveAll(List.of(richard, orson, randy));
    }
}
