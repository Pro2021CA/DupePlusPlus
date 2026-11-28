package me.Pro2021CA.dupePlusPlus;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.stream.Stream;

public class BlacklistTabCompleter implements TabCompleter {
    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if(commandSender.hasPermission("dupeplusplus.edit")){
            return Stream.of("list", "reload", "add", "remove", "enchants")
                    .filter(commands -> commands.startsWith(strings[strings.length - 1])).toList();
        }
        return Stream.of("list").filter(commands -> commands.startsWith(strings[strings.length - 1])).toList();
    }
}
