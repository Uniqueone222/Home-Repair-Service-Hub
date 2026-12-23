package edu.sst.homerepairservicehub.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.LinkedHashSet;
import java.util.Set;

public class RepairRequestPatchRequest {
    @NotBlank(message = "Title must not be blank")
    @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
    private String title;

    @NotBlank(message = "Description must not be blank")
    @Size(min = 5, max = 1000, message = "Description must be between 5 and 1000 characters")
    private String description;

    @Size(max = 10, message = "A maximum of 10 tags is allowed")
    private Set<@NotBlank(message = "Tags must not be blank") @Size(min = 1, max = 40, message = "Each tag must be between 1 and 40 characters") String> tags;

    @Positive(message = "Owner ID must be positive")
    private Long ownerId;

    private boolean titleProvided;
    private boolean descriptionProvided;
    private boolean tagsProvided;
    private boolean ownerIdProvided;

    public RepairRequestPatchRequest() {
    }

    public RepairRequestPatchRequest(String title, String description, Set<String> tags, Long ownerId) {
        setTitle(title);
        setDescription(description);
        setTags(tags);
        setOwnerId(ownerId);
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.titleProvided = true; this.title = trim(title); }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.descriptionProvided = true; this.description = trim(description); }
    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tagsProvided = true; this.tags = trimTags(tags); }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerIdProvided = true; this.ownerId = ownerId; }

    @AssertTrue(message = "Supplied patch fields must not be null")
    public boolean isPatchFieldsValid() {
        return (!titleProvided || title != null && !title.isBlank())
                && (!descriptionProvided || description != null && !description.isBlank())
                && (!tagsProvided || tags != null)
                && (!ownerIdProvided || ownerId != null);
    }

    private String trim(String value) { return value == null ? null : value.trim(); }

    private Set<String> trimTags(Set<String> values) {
        if (values == null) return null;
        Set<String> trimmed = new LinkedHashSet<>();
        for (String value : values) trimmed.add(trim(value));
        return trimmed;
    }
}
