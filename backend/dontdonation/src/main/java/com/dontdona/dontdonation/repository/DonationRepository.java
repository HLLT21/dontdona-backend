package com.dontdona.dontdonation.repository;

import com.dontdona.dontdonation.entity.Donation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonationRepository extends JpaRepository<Donation, Long> {
}
