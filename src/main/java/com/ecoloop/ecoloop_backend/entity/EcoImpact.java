package com.ecoloop.ecoloop_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "eco_impact")
public class EcoImpact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long impactId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id", nullable = false, unique = true)
    private User buyer;

    @Column(name = "total_plastic_saved")
    private Double totalPlasticSaved;

    @Column(name = "total_carbon_saved")
    private Double totalCarbonSaved;

    @Column(name = "reward_points")
    private Integer rewardPoints;
}
