package com.unideb.inf.f1sponsors.service;

import com.unideb.inf.f1sponsors.data.entity.SponsorEntity;
import com.unideb.inf.f1sponsors.data.entity.TeamEntity;
import com.unideb.inf.f1sponsors.data.repository.SponsorRepository;
import com.unideb.inf.f1sponsors.data.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {
    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private SponsorRepository sponsorRepository;

    public TeamEntity findTeamById(Long id) {
        return teamRepository.findById(id).orElseThrow(() -> new RuntimeException("Team not found"));
    }

    public TeamEntity saveTeam(TeamEntity teamEntity) {
        SponsorEntity sponsor = sponsorRepository.findByName(teamEntity.getSponsorName())
                .orElseGet(() -> {
                    SponsorEntity s = new SponsorEntity();
                    s.setName(teamEntity.getSponsorName());
                    return sponsorRepository.save(s);
                });
        teamEntity.setSponsor(sponsor);

        return teamRepository.save(teamEntity);
    }

    public List<TeamEntity> findAllTeams() {
        return teamRepository.findAll();
    }

    public void deleteById(Long id) {
        teamRepository.deleteById(id);
    }
    public TeamEntity updateTeam(Long id, TeamEntity teamEntity) {
        TeamEntity existing = findTeamById(id);

        if (teamEntity.getName() != null && !teamEntity.getName().trim().isEmpty()) {
            existing.setName(teamEntity.getName().trim());
        }

        if (teamEntity.getSponsorName() != null) {
            String sponsorName = teamEntity.getSponsorName().trim();
            if (sponsorName.isEmpty()) {
                existing.setSponsor(null);
            } else {
                SponsorEntity sponsor = sponsorRepository.findByName(sponsorName)
                        .orElseGet(() -> {
                            SponsorEntity newSponsor = new SponsorEntity();
                            newSponsor.setName(sponsorName);
                            return newSponsor;
                        });
                existing.setSponsor(sponsorRepository.save(sponsor));
            }
        }

        return teamRepository.save(existing);
    }
}
