package cooksystem.server;

import cooksystem.server.entities.Company;
import cooksystem.server.entities.User;
import cooksystem.server.entities.embaddables.Credentials;
import cooksystem.server.entities.embaddables.Profile;
import cooksystem.server.entities.embaddables.UserState;
import cooksystem.server.repositories.CompanyRepository;
import cooksystem.server.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;

    @Override
    public void run(String... args) throws Exception {
        seedCompanies();
        seedUsers();
    }

    public void seedUsers() {
        if (userRepository.count() == 0) {
            List<Company> companies = companyRepository.findAll();
            Company fedex = companies.stream().filter(c -> c.getName().equalsIgnoreCase("FedEx")).findFirst().orElseThrow();
            Company amazon = companies.stream().filter(c -> c.getName().equalsIgnoreCase("Amazon")).findFirst().orElseThrow();
            Company cookSystems = companies.stream().filter(c -> c.getName().equalsIgnoreCase("CookSystems")).findFirst().orElseThrow();
            Company uberEats = companies.stream().filter(c -> c.getName().equalsIgnoreCase("UberEats")).findFirst().orElseThrow();
            Company happySoft = companies.stream().filter(c -> c.getName().equalsIgnoreCase("Happy Soft")).findFirst().orElseThrow();

            User richard = new User();
            richard.setCredentials(new Credentials("richardmaliyetu", "password1", "richard.maliyetu@example.com"));
            richard.setProfile(new Profile("Richard", "Maliyetu", "5555555555"));
            UserState richardState = new UserState();
            richardState.setAdmin(true);
            richardState.setStatus(UserState.Status.JOINED);
            richard.setUserState(richardState);

            User orson = new User();
            orson.setCredentials(new Credentials("orsonjiang", "password2", "orson.jiang@example.com"));
            orson.setProfile(new Profile("Orson", "Jiang", "6666666666"));
            // default userState applies (active=false, admin=false, status=PENDING)

            User randy = new User();
            randy.setCredentials(new Credentials("randyli", "password3", "randy.li@example.com"));
            randy.setProfile(new Profile("Randy", "Li", "7777777777"));
            UserState randyState = new UserState();
            randyState.setStatus(UserState.Status.JOINED); // override status
            randy.setUserState(randyState);

            User alice = new User();
            alice.setCredentials(new Credentials("alicebrown", "password4", "alice.brown@example.com"));
            alice.setProfile(new Profile("Alice", "Brown", "8888888888"));
            // default userState applies (active=false, admin=false, status=PENDING)

            // --- Assign users to companies (owning side only) ---
            richard.getCompanies().add(fedex);
            richard.getCompanies().add(amazon);
            richard.getCompanies().add(happySoft);

            orson.getCompanies().add(amazon);
            orson.getCompanies().add(uberEats);

            randy.getCompanies().add(cookSystems);

            alice.getCompanies().add(fedex);
            alice.getCompanies().add(uberEats);
            alice.getCompanies().add(cookSystems);

            // Save all users
            userRepository.saveAll(List.of(richard, orson, randy, alice));
        }
    }

    public void seedCompanies() {
        if (companyRepository.count() == 0) {
            Company happySoft = new Company();
            happySoft.setName("Happy Soft");
            happySoft.setDescription("Maker of happy video games");

            Company cookSystems = new Company();
            cookSystems.setName("CookSystems");
            cookSystems.setDescription("Contracts people out to clients");

            Company fedex = new Company();
            fedex.setName("FedEx");
            fedex.setDescription("Global courier delivery services company");

            Company amazon = new Company();
            amazon.setName("Amazon");
            amazon.setDescription("E-commerce and cloud computing giant");

            Company uberEats = new Company();
            uberEats.setName("UberEats");
            uberEats.setDescription("Food delivery platform");

            companyRepository.saveAll(List.of(happySoft, cookSystems, fedex, amazon, uberEats));
        }
    }
}
