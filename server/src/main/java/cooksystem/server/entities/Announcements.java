package cooksystem.server.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Announcements {

    @Id
    @GeneratedValue
    private Long id;

    @CreationTimestamp
    private Timestamp date;

    private String title;
    private String message;

    private Long company; // should be a relation to Company entity
    private Long author;  // should be a relation to User entity
}
