package org.example.javaassign.service;

import org.example.javaassign.model.RepositoryDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GithubService {

    @Value("${github.token}")
    private String token;

    @Value("${github.org}")
    private String org;

    private final RestTemplate restTemplate = new RestTemplate();

    public Map<String, List<RepositoryDTO>> generateAccessReport() {

        Map<String, List<RepositoryDTO>> report = new HashMap<>();

        try {

            // Step 1: Get all repositories
            String repoUrl = "https://api.github.com/orgs/" + org + "/repos";

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            headers.set("Accept", "application/vnd.github+json");

            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<List> repoResponse =
                    restTemplate.exchange(repoUrl, HttpMethod.GET, entity, List.class);

            List<Map<String, Object>> repos = repoResponse.getBody();

            if (repos == null) return report;

            for (Map<String, Object> repo : repos) {

                String repoName = (String) repo.get("name");

                // Step 2: Fetch collaborators
                String collabUrl = "https://api.github.com/repos/" + org + "/" + repoName + "/collaborators";

                ResponseEntity<List> collabResponse =
                        restTemplate.exchange(collabUrl, HttpMethod.GET, entity, List.class);

                List<Map<String, Object>> collaborators = collabResponse.getBody();

                if (collaborators == null) continue;

                for (Map<String, Object> user : collaborators) {

                    String username = (String) user.get("login");

                    Map<String, Boolean> permissions =
                            (Map<String, Boolean>) user.get("permissions");

                    String permission = "read";

                    if (permissions != null) {
                        if (Boolean.TRUE.equals(permissions.get("admin"))) {
                            permission = "admin";
                        } else if (Boolean.TRUE.equals(permissions.get("push"))) {
                            permission = "write";
                        }
                    }

                    RepositoryDTO repositoryDTO =
                            new RepositoryDTO(repoName, permission);

                    report
                            .computeIfAbsent(username, k -> new ArrayList<>())
                            .add(repositoryDTO);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return report;
    }
}