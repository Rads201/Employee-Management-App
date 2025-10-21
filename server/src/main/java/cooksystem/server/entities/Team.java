package cooksystem.server.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Team {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String description;

    // many-to-one relationship with Company entity
    @ManyToOne
    @JoinColumn // defaults to company_id as foreign key
    private Company company;

    // inverse side of the user_team relationship
    @ManyToMany(mappedBy = "teams") // teams set in user entity
    private Set<User> users = new HashSet<>();
}
