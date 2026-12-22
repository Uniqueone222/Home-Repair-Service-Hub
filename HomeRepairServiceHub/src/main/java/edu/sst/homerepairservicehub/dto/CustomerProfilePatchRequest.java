package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.Email;

import java.util.Set;

public class CustomerProfilePatchRequest {
    private String name;

    @Email(message = "Email must be a valid email address")
    private String email;

    private String description;
    private Set<String> tags;

    public CustomerProfilePatchRequest() {
    }

    public CustomerProfilePatchRequest(String name, String email, String description, Set<String> tags) {
        this.name = name;
        this.email = email;
        this.description = description;
        this.tags = tags;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }
}
