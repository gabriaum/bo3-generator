package com.gabriaum.generator.command;

import com.gabriaum.generator.GeneratorMain;
import com.gabriaum.generator.util.Constant;
import com.gabriaum.generator.util.Pageable;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import java.io.File;
import java.util.List;

public class ListCommand extends Command {

    private final GeneratorMain plugin;

    public ListCommand(GeneratorMain plugin) {
        super("bo3list");
        this.plugin = plugin;
    }

    @Override
    public boolean execute(CommandSender sender, String label, String[] args) {
        if (!sender.hasPermission("bo3generator.create")) {
            sender.sendMessage("§cYou don't have permission to use this command!");
            return false;
        }

        List<File> structureFiles = plugin.getStructureManager().getStructureFiles();

        if (structureFiles.isEmpty()) {
            sender.sendMessage(Constant.PREFIX + "§cThere are no BO3 structures!");
            return false;
        }

        Pageable<File> pageable = new Pageable<>(structureFiles, 8);

        int page = 0;

        if (args.length > 0) {
            try {
                page = Integer.parseInt(args[0]) - 1;
            } catch (NumberFormatException e) {
                sender.sendMessage(Constant.PREFIX + "§cOnly numbers are allowed for page number!");
                return false;
            }
        }

        if (page < 0 || page >= pageable.getPageCount()) {
            sender.sendMessage(Constant.PREFIX + "§cPage number must be between 1 and " + pageable.getPageCount() + "!");
            return false;
        }

        sender.sendMessage(Constant.PREFIX + "§eBO3 Structures §7(Page " + (page + 1) + "/" + pageable.getPageCount() + ")");
        for (File file : pageable.getPage(page)) {
            sender.sendMessage("§e- §f" + file.getName().replace(".bo3", ""));
        }

        if (pageable.getPageCount() > 1) {
            sender.sendMessage("§7Use /bo3list <page> to view other pages!");
        }

        return false;
    }

}
