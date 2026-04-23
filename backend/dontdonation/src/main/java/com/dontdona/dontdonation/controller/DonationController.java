package com.dontdona.dontdonation.controller;

import com.dontdona.dontdonation.entity.Donation;
import com.dontdona.dontdonation.repository.DonationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
public class DonationController {
    
    private final DonationRepository donationRepository;

    public DonationController(DonationRepository donationRepository) {
        this.donationRepository = donationRepository;
    }

    @GetMapping
    public Page<Donation> getAllDonations(Pageable pageable) {
        return donationRepository.findAll(pageable);
    }

    @PostMapping
    public Donation createDonation(@RequestBody Donation donation) {
        return donationRepository.save(donation);
    }

    // 테스트 데이터 생성 API
    @GetMapping("/test")
    public String createTestData() {
        donationRepository.save(new Donation("환경 보호 기부", "나무를 심는 기금입니다.", "https://picsum.photos/400/200?random=1", 1000000L, 500000L));
        donationRepository.save(new Donation("어린이 돕기", "아이들의 꿈을 응원합니다.", "https://picsum.photos/400/200?random=2", 2000000L, 100000L));
        return "테스트 데이터 2건이 저장되었습니다!";
    }
}
