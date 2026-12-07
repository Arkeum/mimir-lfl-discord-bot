package fr.dpeynot.mimir.repositories;

import fr.dpeynot.mimir.entities.GuildChannelEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GuildChannelRepository extends MongoRepository<GuildChannelEntity, Long> {
}
