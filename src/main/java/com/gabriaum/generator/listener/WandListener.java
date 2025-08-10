package com.gabriaum.generator.listener;

import lombok.RequiredArgsConstructor;
import com.gabriaum.generator.GeneratorMain;
import com.gabriaum.generator.model.BO3Location;
import com.gabriaum.generator.model.BO3Player;
import com.gabriaum.generator.util.Constant;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

@RequiredArgsConstructor
public class WandListener implements Listener {
    private final GeneratorMain plugin;

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBlockInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack itemInHand = player.getItemInHand();
        if (!Constant.WAND_ITEM.isSimilar(itemInHand)) return;
        if (!player.hasPermission("bo3generator.create")) return;

        event.setCancelled(true);
        Action action = event.getAction();
        BO3Player bo3Player = plugin.getPlayerManager().getOrRegisterPlayer(player.getUniqueId());
        switch (action) {
            case LEFT_CLICK_BLOCK: {
                BO3Location bo3Location = BO3Location.fromBlock(event.getClickedBlock());
                bo3Player.setPos1(bo3Location);

                player.sendMessage(Constant.PREFIX + "§aSet pos §f1§a to §e" + bo3Location + "§a.");
                break;
            }

            case RIGHT_CLICK_BLOCK: {
                BO3Location bo3Location = BO3Location.fromBlock(event.getClickedBlock());
                bo3Player.setPos2(bo3Location);

                player.sendMessage(Constant.PREFIX + "§aSet pos §f2§a to §e" + bo3Location + "§a.");
                break;
            }
        }
    }

}
