package edu.sst.homerepairservicehub.dto;

import java.util.Set;

public class CustomerProfileResponse {
    private Long id;
    private String name;
    private String email;
    private String description;
    private Set<String> tags;

    public CustomerProfileResponse() {
    }

    public CustomerProfileResponse(Long id, String name, String email, String description, Set<String> tags) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.description = description;
        this.tags = tags;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }
}
