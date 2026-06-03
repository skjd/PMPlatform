package com.company.pm.design;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.pm.common.NotFoundException;

@Service
public class DesignAssetService {
    private final DesignAssetMapper mapper;

    public DesignAssetService(DesignAssetMapper mapper) {
        this.mapper = mapper;
    }

    public List<DesignAsset> list(Long projectId) { return mapper.findAll(projectId); }
    public DesignAsset get(Long id) { return mapper.findById(id).orElseThrow(() -> new NotFoundException("Design asset not found")); }

    @Transactional
    public DesignAsset create(DesignAssetRequest request) {
        DesignAsset item = toEntity(new DesignAsset(), request);
        mapper.insert(item);
        return get(item.getId());
    }

    @Transactional
    public DesignAsset update(Long id, DesignAssetRequest request) {
        get(id);
        DesignAsset item = toEntity(new DesignAsset(), request);
        item.setId(id);
        mapper.update(item);
        return get(id);
    }

    @Transactional
    public void delete(Long id) {
        if (mapper.softDelete(id) == 0) {
            throw new NotFoundException("Design asset not found");
        }
    }

    private DesignAsset toEntity(DesignAsset item, DesignAssetRequest request) {
        item.setProjectId(request.getProjectId());
        item.setTaskId(request.getTaskId());
        item.setAssetName(request.getAssetName());
        item.setAssetType(request.getAssetType());
        item.setContentType(request.getContentType());
        item.setExternalLink(request.getExternalLink());
        item.setLocalFilePath(request.getLocalFilePath());
        item.setVersion(request.getVersion());
        item.setDescription(request.getDescription());
        return item;
    }
}
