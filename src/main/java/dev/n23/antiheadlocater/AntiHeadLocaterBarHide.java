package dev.n23.antiheadlocater;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Stops mob and player heads from hiding their wearer on the locator bar.
 *
 * <p>Heads (and carved pumpkins) hide players with the attribute modifier
 * {@code minecraft:waypoint_transmit_range_hide}. Invisibility and sneaking use
 * different modifiers, so removing only this one leaves them working.
 */
public final class AntiHeadLocaterBarHide extends JavaPlugin {

    private static final NamespacedKey ITEM_HIDE_MODIFIER =
            NamespacedKey.minecraft("waypoint_transmit_range_hide");

    private boolean carvedPumpkinHides;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        carvedPumpkinHides = getConfig().getBoolean("carved-pumpkin-hides", true);
        // The server adds the modifier again on every equipment change, so check each tick.
        getServer().getScheduler().runTaskTimer(this, this::revealHeadWearers, 1L, 1L);
    }

    private void revealHeadWearers() {
        for (Player player : getServer().getOnlinePlayers()) {
            AttributeInstance range = player.getAttribute(Attribute.WAYPOINT_TRANSMIT_RANGE);
            if (range == null || range.getModifier(ITEM_HIDE_MODIFIER) == null) {
                continue;
            }
            if (carvedPumpkinHides && isWearingCarvedPumpkin(player)) {
                continue;
            }
            range.removeModifier(ITEM_HIDE_MODIFIER);
        }
    }

    private static boolean isWearingCarvedPumpkin(Player player) {
        ItemStack helmet = player.getInventory().getHelmet();
        return helmet != null && helmet.getType() == Material.CARVED_PUMPKIN;
    }
}
