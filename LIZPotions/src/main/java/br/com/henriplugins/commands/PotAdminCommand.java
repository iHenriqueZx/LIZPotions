package br.com.henriplugins.commands;

import br.com.henriplugins.LIZPotions;
import br.com.henriplugins.models.CustomPotion;
import br.com.henriplugins.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PotAdminCommand implements CommandExecutor {

    private final LIZPotions plugin;

    public PotAdminCommand(LIZPotions plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!sender.hasPermission("lizpotions.admin")) {
            sender.sendMessage(LIZPotions.color("&cYou do not have permission to use this command."));
            return true;
        }

        if (args.length != 4 || !args[0].equalsIgnoreCase("give")) {
            sender.sendMessage(LIZPotions.color("&cCorrect use: /potadmin give <player> <amount> <potion>"));
            return true;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(LIZPotions.color("&cPlayer not found."));
            return true;
        }

        int amount;
        try {
            amount = Integer.parseInt(args[2]);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            sender.sendMessage(LIZPotions.color("&cInvalid quantity."));
            return true;
        }

        String potionId = args[3];
        ItemStack item;

        CustomPotion customPotion = plugin.getConfigManager().getPotionById(potionId);
        if (customPotion != null) {
            item = new ItemBuilder(Material.POTION)
                    .setName(LIZPotions.color(customPotion.getName()))
                    .setLore(customPotion.getLore())
                    .build();
        } else {
            try {
                Material mat = Material.valueOf(potionId.toUpperCase());
                item = new ItemStack(mat);
            } catch (IllegalArgumentException e) {
                sender.sendMessage(LIZPotions.color("&cInvalid potion or material."));
                return true;
            }
        }

        item.setAmount(amount);

        target.getInventory().addItem(item);
        return true;
    }
}
