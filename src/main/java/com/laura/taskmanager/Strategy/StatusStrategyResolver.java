package com.laura.taskmanager.Strategy;

import com.laura.taskmanager.Model.Status;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StatusStrategyResolver {

    private final List<StatusStrategy> strategies;

    public StatusStrategyResolver(List<StatusStrategy> strategies) {
        this.strategies = strategies;
    }

    public StatusStrategy getStrategy(Status status) {

        return strategies.stream()
                .filter(strategy -> strategy.getCurrentStatus() == status)
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException(
                                "No strategy found for status: " + status
                        ));
    }
}