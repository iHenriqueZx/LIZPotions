package br.com.henriplugins.listeners;

import br.com.henriplugins.LIZPotions;
import br.com.henriplugins.models.CustomPotion;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

public class PotionDrinkListener implements Listener {

    private final LIZPotions plugin;

    public PotionDrinkListener(LIZPotions plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPotionDrink(PlayerItemConsumeEvent event) {
        Player player = event.getPlayer();
        ItemStack consumed = event.getItem();

        for (CustomPotion potion : plugin.getConfigManager().getAllPotions()) {
            if (consumed.isSimilar(potion.getItem())) {
                for (PotionEffect effect : potion.getEffects()) {
                    player.addPotionEffect(effect, true);
                }
            }
        }
    }
}
