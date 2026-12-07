package fr.dpeynot.mimir.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
public class GuildEntity {
    @Id
    private Long guildId;

    @OneToMany(mappedBy = "guildId", orphanRemoval = true)
    private Set<GuildChannelEntity> guildAttendanceRegisteredChannel;
}
