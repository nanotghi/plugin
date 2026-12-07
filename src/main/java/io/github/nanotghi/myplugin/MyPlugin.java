package io.github.nanotghi.myplugin;

import io.github.nanotghi.myplugin.command.HelloCommand;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class MyPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        PluginCommand hello = getCommand("hello");
        if (hello != null) {
            hello.setExecutor(new HelloCommand(this));
        }

        getLogger().info("MyPlugin이 활성화되었습니다.");
    }

    @Override
    public void onDisable() {
        getLogger().info("MyPlugin이 비활성화되었습니다.");
    }
}
