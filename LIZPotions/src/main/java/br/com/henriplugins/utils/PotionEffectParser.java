package br.com.henriplugins.utils;

import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import java.util.ArrayList;
import java.util.List;

public class PotionEffectParser {

    public static List<PotionEffect> parseEffects(List<String> effectStrings, int duration) {
        List<PotionEffect> effects = new ArrayList<>();
        for (String part : effectStrings) {
            String[] split = part.split(";");
            if (split.length == 2) {
                try {
                    PotionEffectType type = PotionEffectType.getByName(split[0].toUpperCase().trim());
                    int level = Integer.parseInt(split[1].trim()) - 1;
                    if (type != null) {
                        effects.add(new PotionEffect(type, duration * 20, level));
                    }
                } catch (NumberFormatException ignored) {}
            }
        }
        return effects;
    }
}
