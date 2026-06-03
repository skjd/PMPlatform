package com.company.pm.project;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ProjectMapper {

    @Select("""
            select id, project_code, name, description, status, owner_id, start_date, end_date,
                   created_at, updated_at, deleted
            from pm_project
            where deleted = false
            order by id desc
            """)
    List<Project> findAll();

    @Select("""
            select id, project_code, name, description, status, owner_id, start_date, end_date,
                   created_at, updated_at, deleted
            from pm_project
            where id = #{id} and deleted = false
            """)
    Optional<Project> findById(@Param("id") Long id);

    @Insert("""
            insert into pm_project (project_code, name, description, status, owner_id, start_date, end_date)
            values (#{projectCode}, #{name}, #{description}, #{status}, #{ownerId}, #{startDate}, #{endDate})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Project project);

    @Update("""
            update pm_project
            set project_code = #{projectCode},
                name = #{name},
                description = #{description},
                status = #{status},
                owner_id = #{ownerId},
                start_date = #{startDate},
                end_date = #{endDate},
                updated_at = now()
            where id = #{id} and deleted = false
            """)
    int update(Project project);

    @Update("""
            update pm_project
            set deleted = true,
                updated_at = now()
            where id = #{id} and deleted = false
            """)
    int softDelete(@Param("id") Long id);
}
