package br.com.henriplugins.config;

import br.com.henriplugins.LIZPotions;
import br.com.henriplugins.models.CustomPotion;
import br.com.henriplugins.utils.PotionEffectParser;
import br.com.henriplugins.utils.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.ItemStack;

import java.util.*;

public class ConfigManager {

    private final LIZPotions plugin;
    private final Map<String, CustomPotion> potions = new LinkedHashMap<>();

    public ConfigManager(LIZPotions plugin) {
        this.plugin = plugin;
    }

    public void load() {
        potions.clear();
        plugin.reloadConfig();
        ConfigurationSection sec = plugin.getConfig().getConfigurationSection("potions");
        if (sec == null) return;

        for (String id : sec.getKeys(false)) {
            String path = "potions." + id + ".";
            String name = plugin.getConfig().getString(path + "name", id);
            List<String> lore = plugin.getConfig().getStringList(path + "lore");
            List<String> effectsList = plugin.getConfig().getStringList(path + "effects");
            int time = plugin.getConfig().getInt(path + "time", 60);
            double cost = plugin.getConfig().getDouble(path + "cost", 0.0);
            List<PotionEffect> effects = PotionEffectParser.parseEffects(effectsList, time);

            ItemStack item = new ItemBuilder(Material.POTION)
                    .setName(LIZPotions.color(name))
                    .setLore(lore)
                    .build();

            CustomPotion cp = new CustomPotion(id, name, lore, effects, time, cost, item);
            potions.put(id, cp);
        }
    }

    public boolean isShopEnabled() {
        return plugin.getConfig().getBoolean("shop-enabled");
    }

    public Collection<CustomPotion> getAllPotions() {
        return Collections.unmodifiableCollection(potions.values());
    }

    public CustomPotion getPotionById(String id) {
        return potions.get(id);
    }
}
