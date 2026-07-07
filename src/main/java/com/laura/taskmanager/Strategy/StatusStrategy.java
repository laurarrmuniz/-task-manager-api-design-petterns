package com.laura.taskmanager.Strategy;

import com.laura.taskmanager.Model.Status;

public interface StatusStrategy {

    Status getCurrentStatus();

    boolean canChangeTo(Status newStatus);

}