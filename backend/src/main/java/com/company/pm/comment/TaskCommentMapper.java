package com.company.pm.comment;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface TaskCommentMapper {

    @Select("""
            select id, task_id, project_id, author_id, content, created_at, updated_at, deleted
            from pm_task_comment
            where task_id = #{taskId} and deleted = false
            order by id asc
            """)
    List<TaskComment> findByTaskId(@Param("taskId") Long taskId);

    @Insert("""
            insert into pm_task_comment (task_id, project_id, author_id, content)
            values (#{taskId}, #{projectId}, #{authorId}, #{content})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(TaskComment comment);

    @Update("""
            update pm_task_comment
            set deleted = true, updated_at = now()
            where id = #{id} and deleted = false
            """)
    int softDelete(@Param("id") Long id);
}
