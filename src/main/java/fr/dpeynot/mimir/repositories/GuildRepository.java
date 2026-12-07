package fr.dpeynot.mimir.repositories;

import fr.dpeynot.mimir.entities.GuildEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuildRepository extends MongoRepository<GuildEntity, Long> {

}
