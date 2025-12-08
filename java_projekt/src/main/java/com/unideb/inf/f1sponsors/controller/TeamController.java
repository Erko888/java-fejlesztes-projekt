package com.unideb.inf.f1sponsors.controller;

import com.unideb.inf.f1sponsors.data.entity.TeamEntity;
import com.unideb.inf.f1sponsors.service.TeamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/teams")
public class TeamController {
    final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    public List<TeamEntity> getTeams() {
       return teamService.findAllTeams();
   }

    @GetMapping("/{id}")
    public TeamEntity getTeamById(@PathVariable Long id) {
        return teamService.findTeamById(id);
   }
    @PostMapping("/save")
    public TeamEntity saveTeam(@RequestBody TeamEntity team) {
        return teamService.saveTeam(team);
   }
   @PostMapping("/update/{id}")
   public TeamEntity updateTeam(@RequestBody TeamEntity team, @PathVariable Long id) {
        return teamService.updateTeam(id, team);
   }

    @DeleteMapping("/{id}")
    public void deleteTeamById(@PathVariable Long id) {
        teamService.deleteById(id);
    }




}
