package com.chirag.projects.softlaunch_backend.service;

import com.chirag.projects.softlaunch_backend.dto.project.FileContentResponse;
import com.chirag.projects.softlaunch_backend.dto.project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long projectId, Long userId);

    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}
