package cooksystem.server.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cooksystem.server.entities.Announcements;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcements, Long> {

}
