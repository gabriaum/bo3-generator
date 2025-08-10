package com.gabriaum.generator.command;

import com.gabriaum.generator.GeneratorMain;
import com.gabriaum.generator.util.binary.arena.file.BinaryFileArena;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.io.File;

public class LoadCommand extends Command {

    private final GeneratorMain plugin;

    public LoadCommand(GeneratorMain plugin) {
        super("bo3spawn");
        this.plugin = plugin;
    }

    @Override
    public boolean execute(CommandSender sender, String label, String[] args) {

        if (sender instanceof Player) {

            Player player = (Player) sender;

            if (args.length < 1) {
                player.sendMessage("§aUsage: /bo3spawn <name>");
                return true;
            }

            String bo3Name = args[0];

            BinaryFileArena arena = new BinaryFileArena(new File(plugin.getDataFolder(), bo3Name + ".bo3"));

            if (arena == null) {
                player.sendMessage("§cThe BO3 structure '" + bo3Name + "' does not exist!");
                return true;
            }

            arena.handleSpawn(player.getLocation(), (location, pattern) -> true);

            player.sendMessage("§aThe BO3 structure '" + bo3Name + "' has been spawned!");
        }

        return false;
    }
}
