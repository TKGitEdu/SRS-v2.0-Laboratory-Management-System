package com.lab.iam.service;

import com.lab.iam.entity.EventLog;

import java.util.UUID;

public interface EventLogService {
    void createLog(String message, UUID operatorId);
}
