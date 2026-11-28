package me.Pro2021CA.dupePlusPlus;

import org.bstats.bukkit.Metrics;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static me.Pro2021CA.dupePlusPlus.Blacklist.blacklistedenchants;
import static me.Pro2021CA.dupePlusPlus.Blacklist.blacklisteditems;

public final class DupePlusPlus extends JavaPlugin {
    public static Plugin plugin;

    @Override
    public void onEnable() {
        plugin = this;
        getConfig().options().copyDefaults();
        saveDefaultConfig();
        DupeFunctions.setup(this);
        saveResource("messages.yml", false);
        getCommand("blacklist").setExecutor(new Blacklist());
        getCommand("blacklist").setTabCompleter(new BlacklistTabCompleter());
        getCommand("dupe").setTabCompleter(new DupeTabCompleter());
        getCommand("dupe").setExecutor(new DupeCommand());
        getCommand("nondupeable").setExecutor(new PersistenData());
        getCommand("maxdupe").setExecutor(new MaxDupe());
        blacklisteditems = (List<ItemStack>) DupeFunctions.getConfig().getList("blacklisted items");
        blacklistedenchants = (List<List<String>>) DupeFunctions.getConfig().getList("blacklisted enchants");
        if(blacklisteditems == null){
            blacklisteditems = new ArrayList<>();
        }
        if(blacklistedenchants == null){
            blacklistedenchants = new ArrayList<>();
        }

        int pluginId = 31447;
        Metrics metrics = new Metrics(this, pluginId);

        Bukkit.getPluginManager().registerEvents(new onJoinEvent(), this);

        try {
            UpdateCheckerModrinth.setupUpdateChecker();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void onDisable() {
    }
}
