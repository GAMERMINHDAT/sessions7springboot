package re.edu.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.edu.dto.request.CandidateCreateDTO;
import re.edu.dto.request.CandidateUpdateDTO;
import re.edu.model.Candidate;
import re.edu.repositories.ICandidateRepository;

@Service
@RequiredArgsConstructor
public class CandidateService {

    private final ICandidateRepository candidateRepository;

    public Candidate createCandidate(CandidateCreateDTO dto) {
        Candidate candidate = Candidate.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .age(dto.getAge())
                .yearsOfExperience(dto.getYearsOfExperience())
                .phone(dto.getPhone())
                .build();

        return candidateRepository.save(candidate);
    }

    public Candidate updateCandidate(Integer id, CandidateUpdateDTO dto) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate không tồn tại"));

        candidate.setAddress(dto.getAddress());
        candidate.setBio(dto.getBio());

        return candidateRepository.save(candidate);
    }
}
