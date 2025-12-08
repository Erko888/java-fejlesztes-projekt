package com.unideb.inf.f1sponsors.data.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(name = "sponsors")
public class SponsorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false, name = "name", unique = true)
    private String name;

    @OneToOne(mappedBy = "sponsor")
    @JsonIgnore
    private TeamEntity team;
}
