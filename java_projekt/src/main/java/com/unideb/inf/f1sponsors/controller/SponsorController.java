package com.unideb.inf.f1sponsors.controller;

import com.unideb.inf.f1sponsors.data.entity.SponsorEntity;
import com.unideb.inf.f1sponsors.service.SponsorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sponsors")
public class SponsorController {
    final SponsorService sponsorService;

    public SponsorController(SponsorService sponsorService) {
        this.sponsorService = sponsorService;
    }

    @GetMapping
    public List<SponsorEntity> getSponsors() {
        return sponsorService.findAllSponsors();
    }

    @GetMapping("/{id}")
    public SponsorEntity getSponsorById(@PathVariable Long id) {
        return sponsorService.findSponsorById(id);
    }
    @PostMapping("/save")
    public SponsorEntity save(@RequestBody SponsorEntity sponsor) {
        return sponsorService.saveSponsor(sponsor);
    }
    @PostMapping("/update/{id}")
    public SponsorEntity update(@RequestBody SponsorEntity sponsor, @PathVariable Long id) {
        return sponsorService.updateSponsor(id, sponsor);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        sponsorService.deleteById(id);
    }

}
