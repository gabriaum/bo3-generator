/**
 * BO3-Generator[BO3Creator] plugin
 *
 * Original author: B0bul0
 * Modified by: Gabriaum
 *
 * Note: This version includes some modifications.
 */
package com.gabriaum.generator;

import com.gabriaum.generator.command.*;
import lombok.Getter;
import com.gabriaum.generator.listener.PlayerListener;
import com.gabriaum.generator.listener.WandListener;
import com.gabriaum.generator.manager.PlayerManager;
import com.gabriaum.generator.manager.StructureManager;
import com.gabriaum.generator.util.CommandUtils;
import com.gabriaum.generator.writer.GeneratorWriter;
import org.bukkit.command.Command;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class GeneratorMain extends JavaPlugin {

    private PlayerManager playerManager;
    private GeneratorWriter generatorWriter;
    private StructureManager structureManager;

    @Override
    public void onEnable() {
        this.playerManager = new PlayerManager();
        this.structureManager = new StructureManager(this);
        this.generatorWriter = new GeneratorWriter(this);

        registerEvents(new WandListener(this));
        registerEvents(new PlayerListener(this));

        registerCommand(new CenterCommand(this));
        registerCommand(new CreateCommand(this));
        registerCommand(new WandCommand(this));
        registerCommand(new PosCommand(this, 1));
        registerCommand(new PosCommand(this, 2));
        registerCommand(new ListCommand(this));
        registerCommand(new AliasCommand(this));
        registerCommand(new LoadCommand(this));

        getLogger().info("BO3-Generator has been enabled!");
    }

    @Override
    public void onDisable() {
        if (this.playerManager != null) {
            this.playerManager.clear();
        }

        getLogger().info("BO3-Generator has been disabled!");
    }

    public void registerEvents(Listener listener) {
        getServer().getPluginManager().registerEvents(listener, this);
    }

    public void registerCommand(Command command) {
        CommandUtils.registerCommand(command, this);
    }

}
