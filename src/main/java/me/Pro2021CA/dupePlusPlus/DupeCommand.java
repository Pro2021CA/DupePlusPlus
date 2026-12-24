package me.Pro2021CA.dupePlusPlus;


import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;


import static me.Pro2021CA.dupePlusPlus.DupeFunctions.*;

public class DupeCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if (commandSender instanceof Player p) {


            // check whether the player can dupe
            if(isOnCooldown(p)){
                p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().getString("prefix") + getMessage("dupe.cooldown-message", 0, p.getInventory().getItemInMainHand(),  Math.toIntExact(remainingCooldown(p)))));
                return true;
            }

            // check for arguments
            int dupeamount = 1;
            if (strings.length != 0) {
                try{
                    dupeamount = Integer.parseInt(strings[0]);
                }catch(NumberFormatException ignore){}

            }

            // make sure player is holding something
            if (p.getInventory().getItemInMainHand().getType() == Material.AIR){
                p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().getString("prefix") + getMessage("dupe.air-dupe", dupeamount, null, 0)));
                return true;
            }


            // check if item is blacklisted
            if(blacklisted(p.getInventory().getItemInMainHand())){
                if(DupePlusPlus.plugin.getConfig().getBoolean("blacklist")){
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().getString("prefix") + getMessage("dupe.blacklisted-item", dupeamount, p.getInventory().getItemInMainHand(), 0)));
                    return true;
                }
            }else if(!DupePlusPlus.plugin.getConfig().getBoolean("blacklist")){
                p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().getString("prefix") + getMessage("dupe.blacklisted-item", dupeamount, p.getInventory().getItemInMainHand(), 0)));
                return true;
            }

            // check for maxdupe amount
            if(canDupe(p, dupeamount)){

                // dupe and send inventory full message if needed
                if(dupe(p, dupeamount) == true){
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().getString("prefix") + getMessage("dupe.dupe-message", dupeamount, p.getInventory().getItemInMainHand(), 0)));

                }else{
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().getString("prefix") + getMessage("dupe.inventory-full-message", dupeamount, p.getInventory().getItemInMainHand(), 0)));
                }


                // set the cooldown of the command
                setCooldown(p, Long.parseLong(DupePlusPlus.plugin.getConfig().get("cooldown").toString()));


            }else{
                p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().getString("prefix") + getMessage("dupe.max-dupe-message", maxDupeAmount(p), p.getInventory().getItemInMainHand(), 0)));
            }
        }return true;
    }
}
