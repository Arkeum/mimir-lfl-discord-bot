package fr.dpeynot.mimir.entities;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Document("guilds")
@Getter
public class GuildEntity {
    @Id
    private Long guildId;

    private Set<Long> guildAttendanceRegisteredChannel = new HashSet<>();

    public void registerAttendanceChannel(Long channelId) {
        guildAttendanceRegisteredChannel.add(channelId);
    }

    public void unregisterAttendanceChannel(Long channelId) {
        guildAttendanceRegisteredChannel.remove(channelId);
    }
}
