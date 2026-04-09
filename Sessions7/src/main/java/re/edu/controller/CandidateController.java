package re.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.dto.request.CandidateCreateDTO;
import re.edu.dto.request.CandidateUpdateDTO;
import re.edu.dto.response.ApiResponse;
import re.edu.model.Candidate;
import re.edu.service.CandidateService;

@RestController
@RequestMapping("/api/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;

    @PostMapping
    public ResponseEntity<ApiResponse<Candidate>> createCandidate(
            @Valid @RequestBody CandidateCreateDTO dto
    ) {
        Candidate savedCandidate = candidateService.createCandidate(dto);
        ApiResponse<Candidate> response = new ApiResponse<>("SUCCESS", "Candidate created", savedCandidate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Candidate>> updateCandidate(
            @PathVariable Integer id, @Valid @ModelAttribute CandidateUpdateDTO dto) {
        Candidate updated = candidateService.updateCandidate(id,dto);
        ApiResponse<Candidate> response = new ApiResponse<>("SUCCESS", "Candidate updated", updated);
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
