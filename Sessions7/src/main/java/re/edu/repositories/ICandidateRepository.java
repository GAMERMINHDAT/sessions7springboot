package re.edu.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import re.edu.model.Candidate;

public interface ICandidateRepository extends JpaRepository<Candidate, Integer> {
}
