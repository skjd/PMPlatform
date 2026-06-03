package com.company.pm.comment;

import jakarta.validation.constraints.NotBlank;

public class TaskCommentRequest {
    private Long authorId = 1L;

    @NotBlank
    private String content;

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
