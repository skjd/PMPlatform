package com.company.pm.project;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.pm.common.NotFoundException;

@Service
public class ProjectService {

    private final ProjectMapper projectMapper;

    public ProjectService(ProjectMapper projectMapper) {
        this.projectMapper = projectMapper;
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
        return get(project.getId());
    }

    @Transactional
    public Project update(Long id, ProjectRequest request) {
        get(id);
        Project project = toProject(new Project(), request);
        project.setId(id);
        projectMapper.update(project);
        return get(id);
    }

    @Transactional
    public void delete(Long id) {
        int affected = projectMapper.softDelete(id);
        if (affected == 0) {
            throw new NotFoundException("Project not found");
        }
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
