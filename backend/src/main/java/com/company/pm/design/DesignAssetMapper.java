package com.company.pm.design;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface DesignAssetMapper {
    @Select("""
            <script>
            select id, project_id, task_id, asset_name, asset_type, content_type, external_link,
                   local_file_path, version, description, created_at, updated_at
            from pm_design_asset
            where deleted = false
            <if test="projectId != null">and project_id = #{projectId}</if>
            order by id desc
            </script>
            """)
    List<DesignAsset> findAll(@Param("projectId") Long projectId);

    @Select("""
            select id, project_id, task_id, asset_name, asset_type, content_type, external_link,
                   local_file_path, version, description, created_at, updated_at
            from pm_design_asset
            where id = #{id} and deleted = false
            """)
    Optional<DesignAsset> findById(@Param("id") Long id);

    @Insert("""
            insert into pm_design_asset (
                project_id, task_id, asset_name, asset_type, content_type, external_link,
                local_file_path, version, description
            )
            values (
                #{projectId}, #{taskId}, #{assetName}, #{assetType}, #{contentType}, #{externalLink},
                #{localFilePath}, #{version}, #{description}
            )
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DesignAsset item);

    @Update("""
            update pm_design_asset
            set project_id = #{projectId}, task_id = #{taskId}, asset_name = #{assetName}, asset_type = #{assetType},
                content_type = #{contentType}, external_link = #{externalLink}, local_file_path = #{localFilePath},
                version = #{version}, description = #{description}, updated_at = now()
            where id = #{id} and deleted = false
            """)
    int update(DesignAsset item);

    @Update("update pm_design_asset set deleted = true, updated_at = now() where id = #{id} and deleted = false")
    int softDelete(@Param("id") Long id);
}
