package cooksystem.server.controllers;

import cooksystem.server.dtos.TeamDto;
import cooksystem.server.dtos.TeamRequestDto;
import cooksystem.server.services.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teams")
public class TeamController {

    private TeamService teamService;

    @GetMapping("/{id}")
    public List<TeamDto> getTeams(@PathVariable Long id) throws Exception {
        return teamService.getAllTeams(id);
    }

    @PostMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public TeamDto createTeam(@PathVariable Long id, @RequestBody TeamRequestDto teamRequestDto) throws Exception {
        return teamService.createTeam(id, teamRequestDto);
    }
}
