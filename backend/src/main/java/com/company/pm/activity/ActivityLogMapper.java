package com.company.pm.activity;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ActivityLogMapper {
    @Select("""
            <script>
            select id, project_id, task_id, object_type, object_id, action, old_value, new_value, operator_id, created_at
            from pm_activity_log
            where deleted = false
            <if test="projectId != null">and project_id = #{projectId}</if>
            order by id desc
            </script>
            """)
    List<ActivityLog> findAll(@Param("projectId") Long projectId);

    @Insert("""
            insert into pm_activity_log (
                project_id, task_id, actor_id, action_type, target_type, target_id, detail,
                object_type, object_id, action, old_value, new_value, operator_id
            )
            values (
                #{projectId}, #{taskId}, #{operatorId}, #{action}, #{objectType}, #{objectId}, #{newValue},
                #{objectType}, #{objectId}, #{action}, #{oldValue}, #{newValue}, #{operatorId}
            )
            """)
    int insert(ActivityLog log);
}
