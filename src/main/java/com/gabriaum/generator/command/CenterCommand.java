package com.gabriaum.generator.command;

import com.gabriaum.generator.GeneratorMain;
import com.gabriaum.generator.model.BO3Location;
import com.gabriaum.generator.model.BO3Player;
import com.gabriaum.generator.util.Constant;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CenterCommand extends Command {

    private final GeneratorMain plugin;

    public CenterCommand(GeneratorMain plugin) {
        super("bo3center");
        this.plugin = plugin;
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

        bo3Player.setCenter(bo3Location);
        sender.sendMessage(Constant.PREFIX + "§aSet §fcenter§a to §e" + bo3Location + "§a.");

        return false;
    }

}
