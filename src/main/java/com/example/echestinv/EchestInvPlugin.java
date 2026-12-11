package com.example.echestinv;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class EchestInvPlugin extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        getCommand("echest").setExecutor(this);
        getCommand("inv").setExecutor(this);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cOnly players can use this command.");
            return true;
        }

        if (command.getName().equalsIgnoreCase("echest")) {
            return handleEchest(player, args);
        } else if (command.getName().equalsIgnoreCase("inv")) {
            return handleInv(player, args);
        }
        return false;
    }

    /**
     * /echest          → 打开自己的末影箱，需要 echestinv.echest.self
     * /echest <ID>     → 打开目标玩家的末影箱，需要 echestinv.echest.other
     */
    private boolean handleEchest(Player player, String[] args) {
        if (args.length == 0) {
            if (!player.hasPermission("echestinv.echest.self")) {
                player.sendMessage("§cYou do not have permission to open your own ender chest.");
                return true;
            }
            player.openInventory(player.getEnderChest());
            return true;
        }

        if (args.length == 1) {
            if (!player.hasPermission("echestinv.echest.other")) {
                player.sendMessage("§cYou do not have permission to open another player's ender chest.");
                return true;
            }

            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                player.sendMessage("§cPlayer " + args[0] + " is not online.");
                return true;
            }

            player.openInventory(target.getEnderChest());
            return true;
        }

        player.sendMessage("§cUsage: /echest [player]");
        return true;
    }

    /**
     * /inv <ID> 或 /invess <ID> → 打开目标玩家的背包，需要 echestinv.inv.other
     */
    private boolean handleInv(Player player, String[] args) {
        if (args.length != 1) {
            player.sendMessage("§cUsage: /inv <player>");
            return true;
        }

        if (!player.hasPermission("echestinv.inv.other")) {
            player.sendMessage("§cYou do not have permission to open another player's inventory.");
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            player.sendMessage("§cPlayer " + args[0] + " is not online.");
            return true;
        }

        player.openInventory(target.getInventory());
        return true;
    }
}