package com.gabriaum.generator.command;

import com.gabriaum.generator.GeneratorMain;
import com.gabriaum.generator.model.BO3Location;
import com.gabriaum.generator.model.BO3Player;
import com.gabriaum.generator.util.Constant;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Collections;

public class PosCommand extends Command {

    private final GeneratorMain plugin;
    private final int posId;

    public PosCommand(GeneratorMain plugin, int posId) {
        super("bo3pos" + posId);
        setAliases(Collections.singletonList("bo3" + posId));
        this.plugin = plugin;
        this.posId = posId;
    }

    @Override
    public boolean execute(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cYou must be a player to use this command!");
            return false;
        }

        if (!sender.hasPermission("bo3generator.create")) {
            sender.sendMessage("§cYou don't have permission to use this command!");
            return false;
        }

        Player player = (Player) sender;

        BO3Player bo3Player = plugin.getPlayerManager().getOrRegisterPlayer(player.getUniqueId());
        BO3Location bo3Location = BO3Location.fromLocation(player.getLocation());

        bo3Player.setPos(posId, bo3Location);
        sender.sendMessage(Constant.PREFIX + "§aSet pos §f" + posId + "§a to §e" + bo3Location + "§a.");

        return false;
    }

}
