package edu.sst.homerepairservicehub.service;

import edu.sst.homerepairservicehub.dto.RepairRequestCreateRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestPatchRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestReplaceRequest;
import edu.sst.homerepairservicehub.dto.RepairRequestResponse;
import edu.sst.homerepairservicehub.model.CustomerProfile;
import edu.sst.homerepairservicehub.model.RepairRequest;
import edu.sst.homerepairservicehub.repository.CustomerProfileRepository;
import edu.sst.homerepairservicehub.repository.RepairRequestRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class RepairRequestService {
    private final RepairRequestRepository repository;
    private final CustomerProfileRepository profileRepository;

    public RepairRequestService(RepairRequestRepository repository, CustomerProfileRepository profileRepository) {
        this.repository = repository;
        this.profileRepository = profileRepository;
    }

    @Transactional
    public RepairRequestResponse create(RepairRequestCreateRequest request) {
        requireText(request.getTitle(), "title");
        requireText(request.getDescription(), "description");
        CustomerProfile owner = findOwner(request.getOwnerId());
        RepairRequest listing = new RepairRequest();
        listing.setTitle(request.getTitle().trim());
        listing.setDescription(request.getDescription().trim());
        listing.setTags(normalizeTags(request.getTags()));
        listing.setOwner(owner);
        return toResponse(repository.save(listing));
    }

    @Transactional(readOnly = true)
    public List<RepairRequestResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public RepairRequestResponse findById(Long id) {
        return toResponse(repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Repair request not found: " + id)));
    }

    @Transactional
    public RepairRequestResponse replace(Long id, RepairRequestReplaceRequest request) {
        RepairRequest listing = findEntity(id);
        requireText(request.getTitle(), "title");
        requireText(request.getDescription(), "description");
        CustomerProfile owner = findOwner(request.getOwnerId());
        listing.setTitle(request.getTitle().trim());
        listing.setDescription(request.getDescription().trim());
        listing.setTags(normalizeTags(request.getTags()));
        listing.setOwner(owner);
        return toResponse(repository.save(listing));
    }

    @Transactional
    public RepairRequestResponse patch(Long id, RepairRequestPatchRequest request) {
        RepairRequest listing = findEntity(id);
        if (request.getTitle() != null) {
            requireText(request.getTitle(), "title");
            listing.setTitle(request.getTitle().trim());
        }
        if (request.getDescription() != null) {
            requireText(request.getDescription(), "description");
            listing.setDescription(request.getDescription().trim());
        }
        if (request.getTags() != null) listing.setTags(normalizeTags(request.getTags()));
        if (request.getOwnerId() != null) listing.setOwner(findOwner(request.getOwnerId()));
        return toResponse(repository.save(listing));
    }

    @Transactional(readOnly = true)
    public List<RepairRequestResponse> searchByTag(String tag) {
        if (tag == null || tag.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tag is required");
        return repository.findDistinctByTag(tag.trim()).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<RepairRequestResponse> findByOwnerId(Long ownerId) {
        findOwner(ownerId);
        return repository.findByOwner_Id(ownerId).stream().map(this::toResponse).toList();
    }

    private RepairRequest findEntity(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Repair request not found: " + id));
    }

    private CustomerProfile findOwner(Long ownerId) {
        if (ownerId == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ownerId is required");
        return profileRepository.findById(ownerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer profile not found: " + ownerId));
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

    private RepairRequestResponse toResponse(RepairRequest listing) {
        return new RepairRequestResponse(listing.getId(), listing.getTitle(), listing.getDescription(),
                new LinkedHashSet<>(listing.getTags()), listing.getOwner().getId());
    }
}
