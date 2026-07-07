package com.laura.taskmanager.Strategy;

import com.laura.taskmanager.Model.Status;
import org.springframework.stereotype.Component;

@Component
public class DoneStrategy implements StatusStrategy {

    @Override
    public Status getCurrentStatus() {
        return Status.DONE;
    }

    @Override
    public boolean canChangeTo(Status newStatus) {

        return false;

    }

}