package cooksystem.server.controllers;

import cooksystem.server.dtos.AnnouncementDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/announcement")
public class AnnouncementController {

    // @GetMapping
    // public List<AnnouncementDto> getAnnouncements() {
    // }
}
