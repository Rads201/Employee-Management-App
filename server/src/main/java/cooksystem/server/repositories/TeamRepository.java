package cooksystem.server.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cooksystem.server.entities.Team;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {

}
