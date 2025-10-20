package cooksystem.server.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "user_table")
public class User {

    @Id
    @GeneratedValue
    private Long id;

    private String username;
    private String password;

    private String first;
    private String last;

    private String email;
    private String phone;

    private boolean active;
    private boolean admin;

    private String status;
}
