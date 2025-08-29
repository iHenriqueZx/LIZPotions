package br.com.henriplugins.economy;

import br.com.henriplugins.LIZPotions;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

public class VaultHook {
    private final LIZPotions plugin;
    private Economy economy;
    public VaultHook(LIZPotions plugin) {
        this.plugin = plugin;
    }
    public boolean setupEconomy() {
        if (plugin.getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = Bukkit.getServicesManager().getRegistration(Economy.class);
        if (rsp == null) return false;
        economy = rsp.getProvider();
        return economy != null;
    }
    public Economy getEconomy() { return economy; }
}

