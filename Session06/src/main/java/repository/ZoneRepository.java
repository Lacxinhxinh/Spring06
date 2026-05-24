package repository;

import entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ZoneRepository
        extends JpaRepository<Zone, Long> {
}
