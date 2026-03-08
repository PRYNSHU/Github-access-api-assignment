package org.example.javaassign.client;
import org.example.javaassign.config.GithubConfig;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

@Component
public class GithubApiClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final GithubConfig config;

    public GithubApiClient(GithubConfig config) {
        this.config = config;
    }

    public ResponseEntity<String> getRepositories() {

        String url = "https://api.github.com/orgs/" + config.getOrganization() + "/repos";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + config.getToken());

        HttpEntity<String> entity = new HttpEntity<>(headers);

        return restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
    }
}