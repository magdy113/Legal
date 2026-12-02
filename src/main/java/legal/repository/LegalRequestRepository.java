package legal.repository;

import legal.model.LegalRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LegalRequestRepository extends JpaRepository<LegalRequest, Long> {
}