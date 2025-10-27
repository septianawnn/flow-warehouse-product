package project.id.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.id.model.Finished;

/**
 * @author pi
 */
@Repository
public interface FinishedRepository extends JpaRepository<Finished, Long> {
    Finished findByProductId (String productId);
}
