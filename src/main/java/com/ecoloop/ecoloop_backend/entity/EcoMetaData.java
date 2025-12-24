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
@Table(name = "eco_metadata")
public class EcoMetaData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ecoMetaDataId;

    @OneToOne(fetch =FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private Product product;

    @Column(name = "carbon_saved_in_grams")
    private Double carbonSavedGrams;

    @Column(name = "plastic_saved_in_grams")
    private Double plasticSavedGrams;

    @Column(name = "material_type")
    private String materialType;

    @Column(name = "certification_type")
    private String certificationType;
}
