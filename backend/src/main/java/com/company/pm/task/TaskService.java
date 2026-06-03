package com.company.pm.task;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.pm.activity.ActivityLogService;
import com.company.pm.common.NotFoundException;

@Service
public class TaskService {

    private final TaskMapper taskMapper;
    private final ActivityLogService activityLogService;

    public TaskService(TaskMapper taskMapper, ActivityLogService activityLogService) {
        this.taskMapper = taskMapper;
        this.activityLogService = activityLogService;
    }

    public List<Task> list(Long projectId) {
        return taskMapper.findAll(projectId);
    }

    public Task get(Long id) {
        return taskMapper.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found"));
    }

    @Transactional
    public Task create(TaskRequest request) {
        Task task = toTask(new Task(), request);
        taskMapper.insert(task);
        Task created = get(task.getId());
        activityLogService.record(created.getProjectId(), created.getId(), "TASK", created.getId(), "CREATE", null, created.getTitle());
        return created;
    }

    @Transactional
    public Task update(Long id, TaskRequest request) {
        Task oldTask = get(id);
        Task task = toTask(new Task(), request);
        task.setId(id);
        taskMapper.update(task);
        Task updated = get(id);
        activityLogService.record(updated.getProjectId(), updated.getId(), "TASK", updated.getId(), "UPDATE", oldTask.getTitle(), updated.getTitle());
        return updated;
    }

    @Transactional
    public void delete(Long id) {
        Task oldTask = get(id);
        int affected = taskMapper.softDelete(id);
        if (affected == 0) {
            throw new NotFoundException("Task not found");
        }
        activityLogService.record(oldTask.getProjectId(), oldTask.getId(), "TASK", oldTask.getId(), "DELETE", oldTask.getTitle(), null);
    }

    private Task toTask(Task task, TaskRequest request) {
        task.setProjectId(request.getProjectId());
        task.setParentTaskId(request.getParentTaskId());
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setTaskType(request.getTaskType().name());
        task.setStatus(request.getStatus().name());
        task.setPriority(request.getPriority().name());
        task.setAssigneeId(request.getAssigneeId());
        task.setReporterId(request.getReporterId());
        task.setDueDate(request.getDueDate());
        task.setCompletedAt(request.getStatus() == TaskStatus.DONE ? OffsetDateTime.now() : null);
        return task;
    }
}
