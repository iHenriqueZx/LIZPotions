package br.com.henriplugins.commands;

import br.com.henriplugins.LIZPotions;
import br.com.henriplugins.gui.PotionShopGUI;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
public class PotCommand implements CommandExecutor {
    private final LIZPotions plugin;
    public PotCommand(LIZPotions plugin) {
        this.plugin = plugin;
    }
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Players only.");
            return true;
        }
        Player p = (Player) sender;
        PotionShopGUI.open(p, plugin.getConfigManager().getAllPotions());
        return true;
    }
}
