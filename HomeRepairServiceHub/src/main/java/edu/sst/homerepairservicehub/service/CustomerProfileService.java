package edu.sst.homerepairservicehub.service;

import edu.sst.homerepairservicehub.dto.CustomerProfileCreateRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfilePatchRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileReplaceRequest;
import edu.sst.homerepairservicehub.dto.CustomerProfileResponse;
import edu.sst.homerepairservicehub.model.CustomerProfile;
import edu.sst.homerepairservicehub.repository.CustomerProfileRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class CustomerProfileService {
    private final CustomerProfileRepository repository;

    public CustomerProfileService(CustomerProfileRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CustomerProfileResponse create(CustomerProfileCreateRequest request) {
        requireText(request.getName(), "name");
        requireText(request.getEmail(), "email");
        requireText(request.getDescription(), "description");
        checkEmail(request.getEmail(), null);
        CustomerProfile profile = new CustomerProfile();
        profile.setName(request.getName().trim());
        profile.setEmail(request.getEmail().trim());
        profile.setDescription(request.getDescription().trim());
        profile.setTags(normalizeTags(request.getTags()));
        return toResponse(repository.save(profile));
    }

    @Transactional(readOnly = true)
    public List<CustomerProfileResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CustomerProfileResponse findById(Long id) {
        return toResponse(repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer profile not found: " + id)));
    }

    @Transactional
    public CustomerProfileResponse replace(Long id, CustomerProfileReplaceRequest request) {
        CustomerProfile profile = findEntity(id);
        requireText(request.getName(), "name");
        requireText(request.getEmail(), "email");
        requireText(request.getDescription(), "description");
        checkEmail(request.getEmail(), id);
        profile.setName(request.getName().trim());
        profile.setEmail(request.getEmail().trim());
        profile.setDescription(request.getDescription().trim());
        profile.setTags(normalizeTags(request.getTags()));
        return toResponse(repository.save(profile));
    }

    @Transactional
    public CustomerProfileResponse patch(Long id, CustomerProfilePatchRequest request) {
        CustomerProfile profile = findEntity(id);
        if (request.getName() != null) {
            requireText(request.getName(), "name");
            profile.setName(request.getName().trim());
        }
        if (request.getEmail() != null) {
            requireText(request.getEmail(), "email");
            checkEmail(request.getEmail(), id);
            profile.setEmail(request.getEmail().trim());
        }
        if (request.getDescription() != null) {
            requireText(request.getDescription(), "description");
            profile.setDescription(request.getDescription().trim());
        }
        if (request.getTags() != null) {
            profile.setTags(normalizeTags(request.getTags()));
        }
        return toResponse(repository.save(profile));
    }

    @Transactional(readOnly = true)
    public List<CustomerProfileResponse> searchByTag(String tag) {
        if (tag == null || tag.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tag is required");
        return repository.findDistinctByTag(tag.trim()).stream().map(this::toResponse).toList();
    }

    private CustomerProfile findEntity(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer profile not found: " + id));
    }

    private void checkEmail(String email, Long excludedId) {
        repository.findByEmailIgnoreCase(email.trim()).ifPresent(existing -> {
            if (!existing.getId().equals(excludedId)) throw new ResponseStatusException(HttpStatus.CONFLICT, "Contact email already exists");
        });
    }

    private Set<String> normalizeTags(Set<String> tags) {
        if (tags == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tags is required");
        Set<String> normalized = new LinkedHashSet<>();
        for (String tag : tags) {
            if (tag == null || tag.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tags must not contain blank values");
            normalized.add(tag.trim().toLowerCase(Locale.ROOT));
        }
        return normalized;
    }

    private void requireText(String value, String field) {
        if (value == null || value.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " is required");
    }

    private CustomerProfileResponse toResponse(CustomerProfile profile) {
        return new CustomerProfileResponse(profile.getId(), profile.getName(), profile.getEmail(),
                profile.getDescription(), new LinkedHashSet<>(profile.getTags()));
    }
}
