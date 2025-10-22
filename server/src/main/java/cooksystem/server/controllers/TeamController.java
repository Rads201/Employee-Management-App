package cooksystem.server.controllers;

import cooksystem.server.dtos.TeamDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teams")
public class TeamController {

    // @GetMapping
    // public List<TeamDto> getTeams() {
    // }
}
