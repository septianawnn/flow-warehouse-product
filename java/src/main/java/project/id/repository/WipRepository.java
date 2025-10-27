package project.id.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.id.model.Wip;

import java.util.List;
import java.util.Optional;

/**
 * @author pi
 */
@Repository
public interface WipRepository extends JpaRepository<Wip, Long> {
    Wip findByProductIdAndProsess (String productId, String prosess);
    List<Wip> findByProductId (String productId);

}
