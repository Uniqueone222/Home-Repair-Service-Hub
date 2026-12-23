package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.LinkedHashSet;
import java.util.Set;

public class CustomerProfileReplaceRequest {
    @NotBlank(message = "Name is required and must not be blank")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required and must not be blank")
    @Email(message = "Email must be a valid email address")
    @Size(max = 254, message = "Email must not exceed 254 characters")
    private String email;

    @NotBlank(message = "Description is required and must not be blank")
    @Size(min = 5, max = 1000, message = "Description must be between 5 and 1000 characters")
    private String description;

    @NotNull(message = "Tags are required")
    @Size(max = 10, message = "A maximum of 10 tags is allowed")
    private Set<@NotBlank(message = "Tags must not be blank") @Size(min = 1, max = 40, message = "Each tag must be between 1 and 40 characters") String> tags;

    public CustomerProfileReplaceRequest() {
    }

    public CustomerProfileReplaceRequest(String name, String email, String description, Set<String> tags) {
        setName(name);
        setEmail(email);
        setDescription(description);
        setTags(tags);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = trim(name); }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = trim(email); }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = trim(description); }
    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = trimTags(tags); }

    private String trim(String value) { return value == null ? null : value.trim(); }

    private Set<String> trimTags(Set<String> values) {
        if (values == null) return null;
        Set<String> trimmed = new LinkedHashSet<>();
        for (String value : values) trimmed.add(trim(value));
        return trimmed;
    }
}
