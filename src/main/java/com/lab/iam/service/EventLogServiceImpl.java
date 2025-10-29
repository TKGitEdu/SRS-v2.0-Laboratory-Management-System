package com.lab.iam.service;

import com.lab.iam.entity.EventLog;
import com.lab.iam.repository.EventLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class EventLogServiceImpl implements EventLogService {

    private final EventLogRepository eventLogRepository;

    @Autowired
    public EventLogServiceImpl(EventLogRepository eventLogRepository) {
        this.eventLogRepository = eventLogRepository;
    }

    @Override
    public void createLog(String message, UUID operatorId) {
        EventLog eventLog = new EventLog();
        eventLog.setMessage(message);
        eventLog.setOperatorId(operatorId);
        eventLog.setTimestamp(LocalDateTime.now());
        eventLogRepository.save(eventLog);
    }
}
