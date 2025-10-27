package project.id.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.id.model.BOM;

import java.util.List;

/**
 * @author pi
 */
@Repository
public interface BomRepository extends JpaRepository<BOM, String> {
    List<BOM> findAllByProductId(String productId);
}
