package fr.dpeynot.mimir.modules.ordnance.commands;

import org.springframework.beans.factory.annotation.Value;

public class ListPlayersCommand {

    @Value("${command.ordnance.list-players}")
    private String command;

    @Value("${command.ordnance.list-players.short}")
    private String shortCommand;
}
