package com.laura.taskmanager.DTO;

import com.laura.taskmanager.Model.Status;

public class UpdateStatusRequest {

    private Status status;

    public UpdateStatusRequest() {
    }

    public UpdateStatusRequest(Status status) {
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}