package project.id.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import project.id.model.Raw;

import java.util.List;

/**
 * @author pi
 */
@Repository
public interface RawRepository extends JpaRepository<Raw, Long> {
    Raw findByRawId (String rawId);
}
