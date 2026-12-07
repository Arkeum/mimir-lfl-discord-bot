package fr.dpeynot.mimir.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class GuildChannelEntity {
    @Id
    private Long channelId;

    @ManyToOne()
    private GuildEntity guildId;
}
