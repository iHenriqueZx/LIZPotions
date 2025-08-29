package br.com.henriplugins.models;

import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

import java.util.List;

public class CustomPotion {

    private final String id;
    private final String name;
    private final List<String> lore;
    private final List<PotionEffect> effects;
    private final int duration;
    private final double price;
    private final ItemStack item;

    public CustomPotion(String id, String name, List<String> lore, List<PotionEffect> effects, int duration, double price, ItemStack item) {
        this.id = id;
        this.name = name;
        this.lore = lore;
        this.effects = effects;
        this.duration = duration;
        this.price = price;
        this.item = item;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getLore() { return lore; }
    public List<PotionEffect> getEffects() { return effects; }
    public int getDuration() { return duration; }
    public double getPrice() { return price; }
    public ItemStack getItem() { return item; }
}
