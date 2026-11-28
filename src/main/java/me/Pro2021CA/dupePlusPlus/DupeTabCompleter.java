package me.Pro2021CA.dupePlusPlus;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DupeTabCompleter implements TabCompleter {
    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        List<String> completions = new ArrayList<>();
        for(int i = 0; i<DupeFunctions.maxDupeAmount((Player) commandSender); i++) {
            if (String.valueOf(i + 1).startsWith(strings[strings.length - 1])){
                completions.add(String.valueOf(i + 1));
            }

        }
        return completions;
    }
}
