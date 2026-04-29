package com.rewards.rewardCalculator.service;

import com.rewards.rewardCalculator.exception.InvalidTransactionException;
import com.rewards.rewardCalculator.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Service to calculate reward points.
 */
@Service
public class RewardService {

    /**
     * Calculates reward points based on transaction amount.
     */
    public int calculatePoints(double amount) {

        if (amount < 0) {
            throw new InvalidTransactionException("Amount cannot be negative");
        }

        int points = 0;

        if (amount > 100) {
            points += (int) ((amount - 100) * 2);
            amount = 100;
        }

        if (amount > 50) {
            points += (int) (amount - 50);
        }

        return points;
    }

    /**
     * Calculates monthly and total rewards per customer.
     */
    public Map<String, Map<String, Integer>> calculateRewards(List<Transaction> transactions) {

        Map<String, Map<String, Integer>> result = new HashMap<>();

        for (Transaction t : transactions) {

            String customer = t.getCustomerId();
            String month = t.getDate().getMonth().toString();
            int points = calculatePoints(t.getAmount());

            result.computeIfAbsent(customer, c -> new LinkedHashMap<>())
                    .merge(month, points, Integer::sum);
        }

        // Add TOTAL at the end
        for (Map<String, Integer> customerData : result.values()) {

            int total = customerData.values()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            customerData.put("TOTAL", total);
        }

        return result;
    }
}