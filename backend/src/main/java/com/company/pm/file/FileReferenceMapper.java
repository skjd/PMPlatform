package com.company.pm.file;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface FileReferenceMapper {
    @Select("""
            <script>
            select id, project_id, task_id, file_name, file_path, file_type, version, description, created_at, updated_at
            from pm_file_reference
            where deleted = false
            <if test="projectId != null">and project_id = #{projectId}</if>
            order by id desc
            </script>
            """)
    List<FileReference> findAll(@Param("projectId") Long projectId);

    @Select("""
            select id, project_id, task_id, file_name, file_path, file_type, version, description, created_at, updated_at
            from pm_file_reference
            where id = #{id} and deleted = false
            """)
    Optional<FileReference> findById(@Param("id") Long id);

    @Insert("""
            insert into pm_file_reference (project_id, task_id, file_name, file_path, file_type, version, description)
            values (#{projectId}, #{taskId}, #{fileName}, #{filePath}, #{fileType}, #{version}, #{description})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(FileReference item);

    @Update("""
            update pm_file_reference
            set project_id = #{projectId}, task_id = #{taskId}, file_name = #{fileName}, file_path = #{filePath},
                file_type = #{fileType}, version = #{version}, description = #{description}, updated_at = now()
            where id = #{id} and deleted = false
            """)
    int update(FileReference item);

    @Update("update pm_file_reference set deleted = true, updated_at = now() where id = #{id} and deleted = false")
    int softDelete(@Param("id") Long id);
}
