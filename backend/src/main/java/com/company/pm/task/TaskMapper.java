package com.company.pm.task;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface TaskMapper {

    @Select("""
            <script>
            select id, project_id, parent_task_id, title, description, task_type, status, priority,
                   assignee_id, reporter_id, due_date, completed_at, created_at, updated_at, deleted
            from pm_task
            where deleted = false
            <if test="projectId != null">
              and project_id = #{projectId}
            </if>
            order by id desc
            </script>
            """)
    List<Task> findAll(@Param("projectId") Long projectId);

    @Select("""
            select id, project_id, parent_task_id, title, description, task_type, status, priority,
                   assignee_id, reporter_id, due_date, completed_at, created_at, updated_at, deleted
            from pm_task
            where id = #{id} and deleted = false
            """)
    Optional<Task> findById(@Param("id") Long id);

    @Insert("""
            insert into pm_task (
                project_id, parent_task_id, title, description, task_type, status, priority,
                assignee_id, reporter_id, due_date, completed_at
            )
            values (
                #{projectId}, #{parentTaskId}, #{title}, #{description}, #{taskType}, #{status}, #{priority},
                #{assigneeId}, #{reporterId}, #{dueDate}, #{completedAt}
            )
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Task task);

    @Update("""
            update pm_task
            set project_id = #{projectId},
                parent_task_id = #{parentTaskId},
                title = #{title},
                description = #{description},
                task_type = #{taskType},
                status = #{status},
                priority = #{priority},
                assignee_id = #{assigneeId},
                reporter_id = #{reporterId},
                due_date = #{dueDate},
                completed_at = #{completedAt},
                updated_at = now()
            where id = #{id} and deleted = false
            """)
    int update(Task task);

    @Update("""
            update pm_task
            set deleted = true,
                updated_at = now()
            where id = #{id} and deleted = false
            """)
    int softDelete(@Param("id") Long id);
}
