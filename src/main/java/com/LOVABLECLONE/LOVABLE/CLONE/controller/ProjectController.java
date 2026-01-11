package com.LOVABLECLONE.LOVABLE.CLONE.controller;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectSummaryResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.security.AuthUtil;
import com.LOVABLECLONE.LOVABLE.CLONE.service.ProjectService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@AllArgsConstructor
public class ProjectController {



   private final ProjectService projectService;


    @GetMapping
    public ResponseEntity<List<ProjectSummaryResponse>> getMyProject(){
        return ResponseEntity.ok(projectService.getUserProjects());

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectbyId(@PathVariable Long id){

        return ResponseEntity.ok(projectService.getUserProjectsById(id ));

    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest request){

        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id, @Valid @RequestBody ProjectRequest request){

        return ResponseEntity.ok(projectService.updateProjects(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }


}
