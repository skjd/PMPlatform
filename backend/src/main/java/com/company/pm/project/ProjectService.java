package com.company.pm.project;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.pm.activity.ActivityLogService;
import com.company.pm.common.NotFoundException;

@Service
public class ProjectService {

    private final ProjectMapper projectMapper;
    private final ActivityLogService activityLogService;

    public ProjectService(ProjectMapper projectMapper, ActivityLogService activityLogService) {
        this.projectMapper = projectMapper;
        this.activityLogService = activityLogService;
    }

    public List<Project> list() {
        return projectMapper.findAll();
    }

    public Project get(Long id) {
        return projectMapper.findById(id)
                .orElseThrow(() -> new NotFoundException("Project not found"));
    }

    @Transactional
    public Project create(ProjectRequest request) {
        Project project = toProject(new Project(), request);
        projectMapper.insert(project);
        Project created = get(project.getId());
        activityLogService.record(created.getId(), null, "PROJECT", created.getId(), "CREATE", null, created.getName());
        return created;
    }

    @Transactional
    public Project update(Long id, ProjectRequest request) {
        Project oldProject = get(id);
        Project project = toProject(new Project(), request);
        project.setId(id);
        projectMapper.update(project);
        Project updated = get(id);
        activityLogService.record(id, null, "PROJECT", id, "UPDATE", oldProject.getName(), updated.getName());
        return updated;
    }

    @Transactional
    public void delete(Long id) {
        Project oldProject = get(id);
        int affected = projectMapper.softDelete(id);
        if (affected == 0) {
            throw new NotFoundException("Project not found");
        }
        activityLogService.record(id, null, "PROJECT", id, "DELETE", oldProject.getName(), null);
    }

    private Project toProject(Project project, ProjectRequest request) {
        project.setProjectCode(request.getProjectCode());
        project.setName(request.getName());
        project.setDescription(request.getDescription());
        project.setStatus(request.getStatus());
        project.setOwnerId(request.getOwnerId());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());
        return project;
    }
}
