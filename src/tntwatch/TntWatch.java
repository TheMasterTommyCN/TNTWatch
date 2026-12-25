package tntwatch;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TntWatch extends JavaPlugin implements Listener {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final File logFile = new File("/home/chongyun/mc/logs/tntwatch.log");
    private long lastLog = 0L;
    private String lastPlayer = "";

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("TntWatch enabled (TNT minecart logger)");
    }

    private synchronized void log(String kind, String player, String what, Location loc) {
        try {
            File dir = logFile.getParentFile();
            if (dir != null && !dir.exists()) dir.mkdirs();
            try (PrintWriter pw = new PrintWriter(new FileWriter(logFile, true))) {
                pw.printf("%s|%s|%s|%s|%d|%d|%d%n",
                        LocalDateTime.now().format(FMT), kind, player, what,
                        loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
            }
        } catch (Exception e) {
            getLogger().warning("log failed: " + e);
        }
    }

    @EventHandler
    public void onEntityPlace(EntityPlaceEvent e) {
        Entity ent = e.getEntity();
        Player p = e.getPlayer();
        if (ent == null || p == null) return;
        if (ent.getType() == EntityType.TNT_MINECART) {
            log("TNT_MINECART", p.getName(), "entity_place", ent.getLocation());
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        ItemStack it = e.getItem();
        if (it == null) return;
        if (it.getType() != Material.TNT_MINECART) return;
        switch (e.getAction()) {
            case RIGHT_CLICK_BLOCK:
            case RIGHT_CLICK_AIR:
                break;
            default:
                return;
        }
        long now = System.currentTimeMillis();
        if (now - lastLog < 300L && lastPlayer.equals(e.getPlayer().getName())) return;
        lastLog = now;
        lastPlayer = e.getPlayer().getName();
        log("TNT_MINECART", e.getPlayer().getName(), "item_use", e.getPlayer().getLocation());
    }
}