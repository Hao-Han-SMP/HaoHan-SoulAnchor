package vn.haohan.soulanchor.service;

import java.util.UUID;

import io.papermc.paper.datacomponent.item.ResolvableProfile;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Mannequin;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EntityEquipment;

/** Spawns a native Paper Mannequin visual clone without joining PlayerList. */
public final class TransientFakePlayer {
    private TransientFakePlayer() {}

    public static boolean isFakePlayer(UUID id) {
        return false;
    }

    public static Entity trySpawn(Player source, Location location) {
        if (source == null || location == null || location.getWorld() == null) {
            return null;
        }
        return location.getWorld().spawn(location, Mannequin.class, mannequin -> {
            mannequin.setProfile(ResolvableProfile.resolvableProfile(source.getPlayerProfile()));
            mannequin.setImmovable(true);
            mannequin.setAI(false);
            mannequin.setGravity(false);
            mannequin.setInvulnerable(true);
            mannequin.setSilent(true);
            mannequin.setCollidable(false);
            mannequin.setPersistent(false);
            mannequin.setCustomNameVisible(false);
            mannequin.setRotation(location.getYaw(), location.getPitch());

            EntityEquipment srcEquip = source.getEquipment();
            EntityEquipment dstEquip = mannequin.getEquipment();
            if (srcEquip != null && dstEquip != null) {
                dstEquip.setArmorContents(srcEquip.getArmorContents());
                dstEquip.setItemInMainHand(srcEquip.getItemInMainHand());
                dstEquip.setItemInOffHand(srcEquip.getItemInOffHand());
            }
        });
    }

    public static boolean tryRemove(Entity fake) {
        if (fake != null && fake.isValid()) {
            fake.remove();
            return true;
        }
        return false;
    }
}
