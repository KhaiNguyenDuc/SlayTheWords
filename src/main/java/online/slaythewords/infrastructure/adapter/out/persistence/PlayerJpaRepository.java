package online.slaythewords.infrastructure.adapter.out.persistence;

import online.slaythewords.infrastructure.adapter.out.entity.PlayerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface PlayerJpaRepository extends JpaRepository<PlayerEntity, UUID> {
}
