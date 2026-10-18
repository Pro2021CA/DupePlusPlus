package me.Pro2021CA.dupePlusPlus;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.io.IOException;

public class onJoinEvent implements Listener {
    @EventHandler
    public static void onJoin(PlayerJoinEvent e){
        if(e.getPlayer().hasPermission("dupeplusplus.notify")){
            try {
                if(!UpdateCheckerModrinth.isNewestVersion()){
                    e.getPlayer().sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().getString("prefix") + "Seems like you aren't on the latest version, consider updating to avoid bugs and get access to the newest features :)"));
                }
            } catch (IOException b) {
                throw new RuntimeException(b);
            }
        }
    }
}
