package com.rewards.rewardCalculator.service;

import com.rewards.rewardCalculator.exception.InvalidTransactionException;
import com.rewards.rewardCalculator.model.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for RewardService.
 */
public class RewardServiceTest {

    private RewardService rewardService;

    @BeforeEach
    void setup() {
        rewardService = new RewardService();
    }

    //below 50 → 0 points
    @Test
    void testBelow50() {
        assertEquals(0, rewardService.calculatePoints(40));
    }

    //between 50 and 100 → 1 point per dollar over 50
    @Test
    void testBetween50And100() {
        // 80 → 30 points
        assertEquals(30, rewardService.calculatePoints(80));
    }

    //above 100 → (50 + 2x remaining)
    @Test
    void testAbove100() {
        // 120 → 50 + (20*2) = 90
        assertEquals(90, rewardService.calculatePoints(120));
    }

    //exact boundary 100
    @Test
    void testExact100() {
        // 100 → 50 points
        assertEquals(50, rewardService.calculatePoints(100));
    }

    //negative value test
    @Test
    void testNegativeAmountThrowsException() {
        assertThrows(InvalidTransactionException.class,
                () -> rewardService.calculatePoints(-10));
    }

    @Test
    void testMultipleCustomers() {
        List<Transaction> txns = List.of(
                new Transaction("C1", 120, LocalDate.of(2024,1,10)),
                new Transaction("C2", 80, LocalDate.of(2024,2,10))
        );

        var result = rewardService.calculateRewards(txns);

        assertTrue(result.containsKey("C1"));
        assertTrue(result.containsKey("C2"));
    }

    @Test
    void testZeroAmount() {
        assertEquals(0, rewardService.calculatePoints(0));
    }
}
