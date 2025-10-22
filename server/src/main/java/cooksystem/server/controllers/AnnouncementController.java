package cooksystem.server.controllers;

import cooksystem.server.dtos.AnnouncementDto;
import cooksystem.server.dtos.AnnouncementRequestDto;
import cooksystem.server.services.AnnouncementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/announcements")
public class AnnouncementController {

    private AnnouncementService announcementService;

    @GetMapping("/{id}")
    public List<AnnouncementDto> getAnnouncements(@PathVariable Long id) throws Exception {
        return announcementService.getAllAnnouncements(id);
    }

    @PostMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public AnnouncementDto createAnnouncement(@PathVariable Long id, @RequestBody AnnouncementRequestDto announcementRequestDto) throws Exception {
        return announcementService.createAnnouncement(id, announcementRequestDto);
    }
}
