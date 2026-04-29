package com.rewards.rewardCalculator.controller;

import com.rewards.rewardCalculator.model.Transaction;
import com.rewards.rewardCalculator.service.RewardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for reward endpoints.
 */
@RestController
@RequestMapping("/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    /**
     * Returns reward summary for customers.
     */
    @GetMapping
    public Map<String, Map<String, Integer>> getRewards() {

        List<Transaction> transactions = List.of(

                new Transaction("Jhon", 1200, LocalDate.of(2026, 1, 10)),
                new Transaction("Jhon", 750, LocalDate.of(2026, 2, 12)),
                new Transaction("Jhon", 450, LocalDate.of(2026, 3, 5)),
                new Transaction("Jhon", 290, LocalDate.of(2026, 4, 9)),

                new Transaction("Hemanth", 150, LocalDate.of(2026, 1, 1)),
                new Transaction("Hemanth", 190, LocalDate.of(2026, 2, 20)),
                new Transaction("Hemanth", 900, LocalDate.of(2026, 3, 25)),

                new Transaction("Ashithos", 40, LocalDate.of(2026, 1, 15)),
                new Transaction("Ashithos", 65, LocalDate.of(2026, 2, 18)),
                new Transaction("Ashithos", 120, LocalDate.of(2026, 3, 30))
        );

        return rewardService.calculateRewards(transactions);
    }
}
