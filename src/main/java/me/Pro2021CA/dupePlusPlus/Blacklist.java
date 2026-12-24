package me.Pro2021CA.dupePlusPlus;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static me.Pro2021CA.dupePlusPlus.BlacklistGui.openBlacklistGui;
import static me.Pro2021CA.dupePlusPlus.DupeFunctions.getMessage;

public class Blacklist implements CommandExecutor {
    public static List<ItemStack> blacklisteditems;
    public static List<List<String>> blacklistedenchants;
    private static List<String> enchantments1;

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if (commandSender instanceof Player p){

            // check if argument is set
            if (strings.length == 0) {
                p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.no-arguments", null, null, null)));
                return true;

            // get list of blacklisted items
            }else if (strings[0].equals("list")){
                openBlacklistGui(p);
            // blacklist an item
            }else if (strings[0].equals("add")){
                if(!p.hasPermission("dupeplusplus.edit")) {
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.no-change-permission", null, null, null)));
                    return true;
                }
                if (p.getInventory().getItemInMainHand().getType() == Material.AIR && strings.length != 2) {
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.air-blacklist", null, null, null)));
                    return true;
                }

                Material material;
                if(strings.length == 1){
                    material = p.getInventory().getItemInMainHand().getType();
                }else{
                    material = Material.matchMaterial(strings[1].toUpperCase());
                    if(material == null){
                        p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.no-item-found", null, null, null)));
                        return true;
                    }
                }
                ItemStack item = new ItemStack(material);
                item.setLore(p.getInventory().getItemInMainHand().getLore());

                // check if it's already blacklisted
                if (blacklisteditems.contains(item)){
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.already-blacklist", null, p.getInventory().getItemInMainHand(), null)));
                    return true;
                }
                p.sendMessage(MiniMessage.miniMessage().deserialize( DupePlusPlus.plugin.getConfig().getString("prefix") + getMessage("blacklist.item-blacklisted", null, p.getInventory().getItemInMainHand(), null)));
                // blacklist the item
                blacklisteditems.add(item);
                DupeFunctions.getConfig().set("blacklisted items", blacklisteditems);
                DupeFunctions.save();


            }else if(strings[0].equals("remove")){
                if(!p.hasPermission("dupeplusplus.edit")) {
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.no-change-permission", null, null, null)));
                    return true;
                }
                Material material;
                if(strings.length == 1){
                    material = p.getInventory().getItemInMainHand().getType();
                }else{
                    material = Material.matchMaterial(strings[1].toUpperCase());
                    if(material == null){
                        p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.no-item-found", null, null, null)));
                        return true;
                    }
                }
                if(material == Material.AIR){
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.air-blacklist", null, null, null)));
                    return true;
                }
                ItemStack item = new ItemStack(material);
                item.setLore(p.getInventory().getItemInMainHand().getLore());

                // check if item is blacklisted
                if(blacklisteditems.contains(item)){
                    blacklisteditems.remove(item);
                    DupeFunctions.getConfig().set("blacklisted items", blacklisteditems);
                    DupeFunctions.save();
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.blacklist-remove", null, p.getInventory().getItemInMainHand(), null)));
                    return true;
                }else{
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.not-blacklisted", null, p.getInventory().getItemInMainHand(), null)));
                    return true;
                }
            }
            else if(strings[0].equals("enchants")){
                if(!p.hasPermission("dupeplusplus.edit")) {
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.no-change-permission", null, null, null)));
                    return true;
                }
                if(blacklistedenchants == null){
                    blacklistedenchants = new ArrayList<>();
                }
                enchantments1 = new ArrayList<>();
                Set<Enchantment> enchantments = p.getInventory().getItemInMainHand().getEnchantments().keySet();
                enchantments.forEach(enchantment -> {
                    if(!enchantments1.contains(enchantment.getName())){
                        enchantments1.add(enchantment.getName());
                    }
                });
                if(p.getInventory().getItemInMainHand().getItemMeta() instanceof EnchantmentStorageMeta enchantmentStorageMeta){
                    enchantmentStorageMeta.getStoredEnchants().keySet().forEach(enchantment -> {
                        if(!enchantments1.contains(enchantment.getName())){
                            enchantments1.add(enchantment.getName());
                        }
                    });
                }
                if(enchantments1.isEmpty()){
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.no-enchants", null, p.getInventory().getItemInMainHand(), null)));
                    return true;
                }
                blacklistedenchants.add(enchantments1);
                DupeFunctions.getConfig().set("blacklisted enchants", blacklistedenchants);
                DupeFunctions.save();
                p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("blacklist.added-enchants", null, p.getInventory().getItemInMainHand(), null)));
            }
            else if(strings[0].equals("reload")){
                DupePlusPlus.plugin.reloadConfig();
                p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + getMessage("config.reloaded", null, null, null)));
                return true;
            }
            else{
                if(!p.hasPermission("dupeplusplus.edit")) {
                    p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + "usage: /blacklist <list>"));
                    return true;
                }
                p.sendMessage(MiniMessage.miniMessage().deserialize(DupePlusPlus.plugin.getConfig().get("prefix") + "usage: /blacklist <list/add/remove/enchants/reload>"));
            }
        }
        return true;
    }
}
