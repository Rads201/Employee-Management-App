package cooksystem.server.services;

import cooksystem.server.dtos.TeamDto;
import cooksystem.server.dtos.TeamRequestDto;

import java.util.List;

public interface TeamService {
    List<TeamDto> getAllTeams(Long id) throws Exception;

    TeamDto createTeam(Long id, TeamRequestDto teamRequestDto) throws Exception;
}
