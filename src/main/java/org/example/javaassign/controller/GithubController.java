package org.example.javaassign.controller;

import org.example.javaassign.model.RepositoryDTO;
import org.example.javaassign.service.GithubService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/github")
public class GithubController {

    private final GithubService githubService;

    public GithubController(GithubService githubService) {
        this.githubService = githubService;
    }

    @GetMapping("/access-report")
    public Map<String, List<RepositoryDTO>> getAccessReport() {
        return githubService.generateAccessReport();
    }
}