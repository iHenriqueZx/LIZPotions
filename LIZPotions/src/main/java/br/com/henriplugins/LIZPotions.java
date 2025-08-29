package br.com.henriplugins;

import br.com.henriplugins.commands.PotCommand;
import br.com.henriplugins.commands.PotAdminCommand;
import br.com.henriplugins.config.ConfigManager;
import br.com.henriplugins.economy.VaultHook;
import br.com.henriplugins.listeners.ShopListener;
import br.com.henriplugins.listeners.PotionDrinkListener;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
public class LIZPotions extends JavaPlugin {
    private static LIZPotions instance;
    private ConfigManager configManager;
    private VaultHook vaultHook;
    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        this.configManager = new ConfigManager(this);
        this.configManager.load();

        this.vaultHook = new VaultHook(this);

        Bukkit.getPluginManager().registerEvents(new PotionDrinkListener(this), this);

        if (getConfig().getBoolean("shop-enabled")) {
            if (vaultHook.setupEconomy() && vaultHook.getEconomy() != null) {
                Bukkit.getPluginManager().registerEvents(new ShopListener(this, vaultHook.getEconomy()), this);
                getCommand("pot").setExecutor(new PotCommand(this));
            } else {
                getLogger().warning("Vault/Economy not found. Potion shop has been disabled.");
                getConfig().set("shop-enabled", false);
                saveConfig();
            }
        }
        getCommand("potadmin").setExecutor(new PotAdminCommand(this));
    }

    @Override
    public void onDisable() {
    }
    public static LIZPotions getInstance() {
        return instance;
    }
    public ConfigManager getConfigManager() {
        return configManager;
    }
    public VaultHook getVaultHook() {
        return vaultHook;
    }
    public static String color(String s) {
        return s == null ? null : s.replace('&', '§');
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (cmd.getName().equalsIgnoreCase("lizpotions") && args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            reloadConfig();
            configManager.load();
            sender.sendMessage(color(getConfig().getString("messages.reloaded", "&aConfig reload.")));
            return true;
        }
        return false;
    }
}
