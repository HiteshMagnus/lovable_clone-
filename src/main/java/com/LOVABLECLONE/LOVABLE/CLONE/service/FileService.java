package com.LOVABLECLONE.LOVABLE.CLONE.service;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.FileNode;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.FileContentResponse;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTress(Long projectId, Long userId);

    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}
