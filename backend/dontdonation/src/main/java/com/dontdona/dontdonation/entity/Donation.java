package com.dontdona.dontdonation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Donation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String description;
    private String image;
    private Long targetAmount;
    private Long currentAmount;

    public Donation(String title, String description, String image, Long targetAmount, Long currentAmount) {
        this.title = title;
        this.description = description;
        this.image = image;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
    }
}
