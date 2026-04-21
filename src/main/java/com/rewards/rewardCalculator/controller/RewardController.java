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

                new Transaction("C1", 120, LocalDate.of(2024, 1, 10)),
                new Transaction("C1", 75, LocalDate.of(2024, 2, 12)),
                new Transaction("C1", 200, LocalDate.of(2024, 3, 5)),
                new Transaction("C1", 290, LocalDate.of(2024, 4, 9)),

                new Transaction("C2", 50, LocalDate.of(2024, 1, 1)),
                new Transaction("C2", 130, LocalDate.of(2024, 2, 20)),
                new Transaction("C2", 90, LocalDate.of(2024, 3, 25)),

                new Transaction("C3", 40, LocalDate.of(2024, 1, 15)),
                new Transaction("C3", 60, LocalDate.of(2024, 2, 18)),
                new Transaction("C3", 110, LocalDate.of(2024, 3, 30))
        );

        return rewardService.calculateRewards(transactions);
    }
}
