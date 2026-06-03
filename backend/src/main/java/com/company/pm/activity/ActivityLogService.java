package com.company.pm.activity;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ActivityLogService {
    private final ActivityLogMapper mapper;

    public ActivityLogService(ActivityLogMapper mapper) {
        this.mapper = mapper;
    }

    public List<ActivityLog> list(Long projectId) {
        return mapper.findAll(projectId);
    }

    public void record(Long projectId, Long taskId, String objectType, Long objectId, String action, String oldValue, String newValue) {
        ActivityLog log = new ActivityLog();
        log.setProjectId(projectId);
        log.setTaskId(taskId);
        log.setObjectType(objectType);
        log.setObjectId(objectId);
        log.setAction(action);
        log.setOldValue(oldValue);
        log.setNewValue(newValue);
        log.setOperatorId(1L);
        mapper.insert(log);
    }
}
