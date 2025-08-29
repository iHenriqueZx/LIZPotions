package br.com.henriplugins.gui;

import br.com.henriplugins.LIZPotions;
import br.com.henriplugins.models.CustomPotion;
import br.com.henriplugins.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.InventoryView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PotionShopGUI {
    public static final String TITLE = ChatColor.DARK_GRAY + "Potions";

    public static void open(Player player, Collection<CustomPotion> potions) {
        int size = ((potions.size() - 1) / 9 + 1) * 9;
        if (size <= 0) size = 9;
        Inventory inv = Bukkit.createInventory(null, size, TITLE);
        for (CustomPotion cp : potions) {
            inv.addItem(buildShopItem(cp));
        }
        player.openInventory(inv);
    }

    public static boolean isShop(InventoryView view) {
        return view != null && view.getTitle() != null && view.getTitle().equals(TITLE);
    }

    public static ItemStack buildShopItem(CustomPotion cp) {
        List<String> lore = new ArrayList<>();
        if (cp.getLore() != null) lore.addAll(cp.getLore());
        lore.add(" ");
        lore.add(ChatColor.GRAY + "Duration: " + ChatColor.WHITE + cp.getDuration() + "s");
        lore.add(ChatColor.GRAY + "Price: " + ChatColor.GREEN + "$" + cp.getPrice());
        lore.add(" ");
        lore.add(ChatColor.GREEN + "Click to buy!");
        lore.add(ChatColor.DARK_GRAY + "ID:" + cp.getId());
        ItemStack item = new ItemBuilder(Material.POTION)
                .setName(LIZPotions.color(cp.getName()))
                .setLore(lore)
                .build();
        ItemMeta meta = item.getItemMeta();
        item.setItemMeta(meta);
        return item;
    }
}
