package br.com.henriplugins.listeners;

import br.com.henriplugins.LIZPotions;
import br.com.henriplugins.gui.PotionShopGUI;
import br.com.henriplugins.models.CustomPotion;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryView;

public class ShopListener implements Listener {

    private final LIZPotions plugin;
    private final Economy economy;

    public ShopListener(LIZPotions plugin, Economy economy) {
        this.plugin = plugin;
        this.economy = economy;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        Player player = (Player) event.getWhoClicked();
        InventoryView view = event.getView();

        if (!PotionShopGUI.isShop(view)) return;

        event.setCancelled(true);

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta() || !clicked.getItemMeta().hasLore()) return;

        for (CustomPotion potion : plugin.getConfigManager().getAllPotions()) {
            boolean isCorrectPotion = false;
            for (String line : clicked.getItemMeta().getLore()) {
                if (line.equalsIgnoreCase("§8ID:" + potion.getId())) {
                    isCorrectPotion = true;
                    break;
                }
            }
            if (!isCorrectPotion) continue;

            if (economy == null) {
                player.sendMessage(LIZPotions.color(plugin.getConfig().getString("messages.no-vault")));
                return;
            }

            double price = potion.getPrice();
            if (economy.has(player, price)) {
                economy.withdrawPlayer(player, price);
                player.getInventory().addItem(potion.getItem());

                String msgBought = LIZPotions.color(
                        plugin.getConfig().getString("messages.bought")
                                .replace("%potion%", potion.getName())
                                .replace("%cost%", String.valueOf(price))
                );
                player.sendMessage(msgBought);

            } else {
                String msgInsufficient = LIZPotions.color(
                        plugin.getConfig().getString("messages.insufficient-funds")
                                .replace("%cost%", String.valueOf(price))
                );
                player.sendMessage(msgInsufficient);
            }

            player.closeInventory();
            return;
        }
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        InventoryView view = event.getView();
        if (PotionShopGUI.isShop(view)) {
            event.setCancelled(true);
        }
    }
}
