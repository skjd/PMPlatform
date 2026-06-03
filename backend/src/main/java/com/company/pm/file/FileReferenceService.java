package com.company.pm.file;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.pm.common.NotFoundException;

@Service
public class FileReferenceService {
    private final FileReferenceMapper mapper;

    public FileReferenceService(FileReferenceMapper mapper) {
        this.mapper = mapper;
    }

    public List<FileReference> list(Long projectId) { return mapper.findAll(projectId); }
    public FileReference get(Long id) { return mapper.findById(id).orElseThrow(() -> new NotFoundException("File reference not found")); }

    @Transactional
    public FileReference create(FileReferenceRequest request) {
        FileReference item = toEntity(new FileReference(), request);
        mapper.insert(item);
        return get(item.getId());
    }

    @Transactional
    public FileReference update(Long id, FileReferenceRequest request) {
        get(id);
        FileReference item = toEntity(new FileReference(), request);
        item.setId(id);
        mapper.update(item);
        return get(id);
    }

    @Transactional
    public void delete(Long id) {
        if (mapper.softDelete(id) == 0) {
            throw new NotFoundException("File reference not found");
        }
    }

    private FileReference toEntity(FileReference item, FileReferenceRequest request) {
        item.setProjectId(request.getProjectId());
        item.setTaskId(request.getTaskId());
        item.setFileName(request.getFileName());
        item.setFilePath(request.getFilePath());
        item.setFileType(request.getFileType());
        item.setVersion(request.getVersion());
        item.setDescription(request.getDescription());
        return item;
    }
}
