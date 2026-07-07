package com.laura.taskmanager.Exception;

import com.laura.taskmanager.Model.Status;

public class InvalidStatusTransitionException extends RuntimeException {

    public InvalidStatusTransitionException(Status current,
                                            Status next) {

        super("Cannot change status from "
                + current
                + " to "
                + next);

    }

}