package me.Pro2021CA.dupePlusPlus;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;


public class onJoinEvent implements Listener {
    @EventHandler
    public static void onJoin(PlayerJoinEvent e){
        if(e.getPlayer().hasPermission("dupeplusplus.notify")){
            if(!UpdateCheckerModrinth.isNewestVersion()){
                String dashes = new String(new char[32]).replace("\0", "-");
                e.getPlayer().sendMessage(MiniMessage.miniMessage().deserialize(dashes + "\n" + DupePlusPlus.plugin.getConfig().getString("prefix") + "Seems like you aren't on the latest version, consider updating to avoid bugs and get access to the newest features :)\n<green>Latest version: <white>" + UpdateCheckerModrinth.latestVersion() + "\n<green>Your version:   <white>" + DupePlusPlus.plugin.getPluginMeta().getVersion() + "\n" + dashes));
            }
        }
    }
}
