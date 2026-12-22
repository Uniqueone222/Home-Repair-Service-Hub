package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public class RepairRequestReplaceRequest {
    @NotBlank(message = "Title is required and must not be blank")
    private String title;

    @NotBlank(message = "Description is required and must not be blank")
    private String description;

    @NotNull(message = "Tags are required")
    private Set<String> tags;

    @NotNull(message = "Owner ID is required")
    private Long ownerId;

    public RepairRequestReplaceRequest() {
    }

    public RepairRequestReplaceRequest(String title, String description, Set<String> tags, Long ownerId) {
        this.title = title;
        this.description = description;
        this.tags = tags;
        this.ownerId = ownerId;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
