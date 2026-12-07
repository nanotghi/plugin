package io.github.nanotghi.myplugin.command;

import io.github.nanotghi.myplugin.MyPlugin;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public final class HelloCommand implements CommandExecutor {

    private final MyPlugin plugin;

    public HelloCommand(MyPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
                             @NotNull String label, @NotNull String[] args) {
        String template = plugin.getConfig().getString("messages.hello", "<green>안녕하세요, <player>님!");
        sender.sendMessage(MiniMessage.miniMessage().deserialize(
                template,
                Placeholder.unparsed("player", sender.getName())
        ));
        return true;
    }
}
