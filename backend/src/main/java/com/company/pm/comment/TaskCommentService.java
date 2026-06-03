package com.company.pm.comment;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.pm.common.NotFoundException;
import com.company.pm.task.Task;
import com.company.pm.task.TaskService;

@Service
public class TaskCommentService {
    private final TaskCommentMapper commentMapper;
    private final TaskService taskService;

    public TaskCommentService(TaskCommentMapper commentMapper, TaskService taskService) {
        this.commentMapper = commentMapper;
        this.taskService = taskService;
    }

    public List<TaskComment> list(Long taskId) {
        taskService.get(taskId);
        return commentMapper.findByTaskId(taskId);
    }

    @Transactional
    public TaskComment create(Long taskId, TaskCommentRequest request) {
        Task task = taskService.get(taskId);
        TaskComment comment = new TaskComment();
        comment.setTaskId(taskId);
        comment.setProjectId(task.getProjectId());
        comment.setAuthorId(request.getAuthorId() == null ? 1L : request.getAuthorId());
        comment.setContent(request.getContent());
        commentMapper.insert(comment);
        return commentMapper.findByTaskId(taskId).stream()
                .filter(item -> item.getId().equals(comment.getId()))
                .findFirst()
                .orElse(comment);
    }

    @Transactional
    public void delete(Long commentId) {
        int affected = commentMapper.softDelete(commentId);
        if (affected == 0) {
            throw new NotFoundException("Comment not found");
        }
    }
}
