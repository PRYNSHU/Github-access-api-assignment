package org.example.javaassign.model;

import lombok.Data;
import java.util.List;

@Data
public class UserAccessDTO {

    private String username;
    private List<RepositoryDTO> repositories;
}