package com.laura.taskmanager.Strategy;

import com.laura.taskmanager.Model.Status;
import org.springframework.stereotype.Component;

@Component
public class InProgressStrategy implements StatusStrategy {

    @Override
    public Status getCurrentStatus() {
        return Status.IN_PROGRESS;
    }

    @Override
    public boolean canChangeTo(Status newStatus) {

        return newStatus == Status.DONE
                || newStatus == Status.PENDING;

    }

}