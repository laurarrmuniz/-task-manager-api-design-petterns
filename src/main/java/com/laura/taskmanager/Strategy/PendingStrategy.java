package com.laura.taskmanager.Strategy;

import com.laura.taskmanager.Model.Status;
import org.springframework.stereotype.Component;

@Component
public class PendingStrategy implements StatusStrategy {

    @Override
    public Status getCurrentStatus() {
        return Status.PENDING;
    }

    @Override
    public boolean canChangeTo(Status newStatus) {

        return newStatus == Status.IN_PROGRESS;

    }

}