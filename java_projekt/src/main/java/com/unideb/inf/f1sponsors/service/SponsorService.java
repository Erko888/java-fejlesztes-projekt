package com.unideb.inf.f1sponsors.service;

import com.unideb.inf.f1sponsors.data.entity.SponsorEntity;
import com.unideb.inf.f1sponsors.data.repository.SponsorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SponsorService {
    @Autowired
    private SponsorRepository sponsorRepository;

    public SponsorEntity findSponsorById(Long id) {
        return sponsorRepository.findById(id).orElseThrow(() -> new RuntimeException("Sponsor not found"));
    }

    public SponsorEntity saveSponsor(SponsorEntity sponsorEntity) {
        return sponsorRepository.save(sponsorEntity);
    }

    public List<SponsorEntity> findAllSponsors() {
        return sponsorRepository.findAll();
    }

    public void deleteById(Long id) {
        sponsorRepository.deleteById(id);
    }

    public SponsorEntity updateSponsor(Long id, SponsorEntity sponsorEntity) {
        SponsorEntity s = findSponsorById(id);
        s.setName(sponsorEntity.getName());
        return sponsorRepository.save(s);
    }



}
