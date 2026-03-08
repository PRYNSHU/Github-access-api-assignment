package org.example.javaassign.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GithubConfig {

    @Value("${github.token}")
    private String token;

    @Value("${github.org}")
    private String organization;

    public String getToken() {
        return token;
    }

    public String getOrganization() {
        return organization;
    }
}