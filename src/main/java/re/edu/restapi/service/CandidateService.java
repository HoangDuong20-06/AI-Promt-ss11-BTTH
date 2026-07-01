package re.edu.restapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.edu.restapi.dto.CandidateDTO;
import re.edu.restapi.entity.Candidate;
import re.edu.restapi.exception.ResourceNotFoundException;
import re.edu.restapi.repository.CandidateRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    @Autowired
    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public List<CandidateDTO> getAllCandidates() {
        return candidateRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public CandidateDTO getCandidateById(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found with id: " + id));
        return mapToDTO(candidate);
    }

    public CandidateDTO createCandidate(CandidateDTO candidateDTO) {
        Candidate candidate = mapToEntity(candidateDTO);
        Candidate savedCandidate = candidateRepository.save(candidate);
        return mapToDTO(savedCandidate);
    }

    public CandidateDTO updateCandidate(Long id, CandidateDTO candidateDTO) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found with id: " + id));

        candidate.setFullName(candidateDTO.getFullName());
        candidate.setContestantNumber(candidateDTO.getContestantNumber());
        candidate.setDateOfBirth(candidateDTO.getDateOfBirth());
        candidate.setNationality(candidateDTO.getNationality());
        candidate.setHeight(candidateDTO.getHeight());
        candidate.setWeight(candidateDTO.getWeight());
        candidate.setRepresentativeRegion(candidateDTO.getRepresentativeRegion());
        candidate.setBiography(candidateDTO.getBiography());
        candidate.setProfileImageUrl(candidateDTO.getProfileImageUrl());

        Candidate updatedCandidate = candidateRepository.save(candidate);
        return mapToDTO(updatedCandidate);
    }

    public void deleteCandidate(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found with id: " + id));
        candidateRepository.delete(candidate);
    }

    // Helper method to map Entity to DTO
    private CandidateDTO mapToDTO(Candidate candidate) {
        return new CandidateDTO(
                candidate.getId(),
                candidate.getFullName(),
                candidate.getContestantNumber(),
                candidate.getDateOfBirth(),
                candidate.getNationality(),
                candidate.getHeight(),
                candidate.getWeight(),
                candidate.getRepresentativeRegion(),
                candidate.getBiography(),
                candidate.getProfileImageUrl()
        );
    }

    // Helper method to map DTO to Entity
    private Candidate mapToEntity(CandidateDTO dto) {
        return new Candidate(
                dto.getId(),
                dto.getFullName(),
                dto.getContestantNumber(),
                dto.getDateOfBirth(),
                dto.getNationality(),
                dto.getHeight(),
                dto.getWeight(),
                dto.getRepresentativeRegion(),
                dto.getBiography(),
                dto.getProfileImageUrl()
        );
    }
}
