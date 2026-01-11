package com.LOVABLECLONE.LOVABLE.CLONE.service.impl;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.FileContentResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.FileNode;
import com.LOVABLECLONE.LOVABLE.CLONE.service.FileService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public List<FileNode> getFileTress(Long projectId, Long userId) {
        return List.of();
    }

    @Override
    public FileContentResponse getFileContent(Long projectId, String path, Long userId) {
        return null;
    }
}
