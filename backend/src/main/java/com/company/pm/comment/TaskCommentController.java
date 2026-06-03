package com.company.pm.comment;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.pm.common.ApiResponse;

@RestController
public class TaskCommentController {
    private final TaskCommentService commentService;

    public TaskCommentController(TaskCommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/api/tasks/{taskId}/comments")
    public ApiResponse<List<TaskComment>> list(@PathVariable Long taskId) {
        return ApiResponse.ok(commentService.list(taskId));
    }

    @PostMapping("/api/tasks/{taskId}/comments")
    public ApiResponse<TaskComment> create(@PathVariable Long taskId, @Valid @RequestBody TaskCommentRequest request) {
        return ApiResponse.ok(commentService.create(taskId, request));
    }

    @DeleteMapping("/api/task-comments/{commentId}")
    public ApiResponse<Void> delete(@PathVariable Long commentId) {
        commentService.delete(commentId);
        return ApiResponse.ok(null);
    }
}
