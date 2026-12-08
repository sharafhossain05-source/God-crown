
package me.sharaf.godcrown;

import org.bukkit.plugin.java.JavaPlugin;

public final class GodCrown extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("GodCrown has awakened!");
        getLogger().info("The Crown is waiting for its owner.");
    }

    @Override
    public void onDisable() {
        getLogger().info("GodCrown has been disabled.");
    }
}
