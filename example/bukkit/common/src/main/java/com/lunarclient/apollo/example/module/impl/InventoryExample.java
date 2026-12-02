/*
 * This file is part of Apollo, licensed under the MIT License.
 *
 * Copyright (c) 2026 Moonsworth
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package com.lunarclient.apollo.example.module.impl;

import com.lunarclient.apollo.example.module.NMSExample;
import com.lunarclient.apollo.example.util.ItemUtil;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public abstract class InventoryExample extends NMSExample implements Listener {

    public boolean inventoryModuleExample(Player player) {
        if (this.isOneEight()) {
            this.inventoryModuleNMSExample(player);
            return false;
        } else {
            this.inventoryModuleCommandExample(player);
            return true;
        }
    }

    public void inventoryModuleCommandExample(Player player) {
        player.performCommand("summon item ~ ~1 ~ {Item:{id:\"minecraft:stone\",Count:1b,components:{\"minecraft:custom_name\":\"UNCLICKABLE\",\"minecraft:custom_data\":{lunar:{unclickable:true}}}}}");
        player.performCommand("summon item ~ ~1 ~ {Item:{id:\"minecraft:paper\",Count:1b,components:{\"minecraft:custom_name\":\"COPY TO CLIPBOARD\",\"minecraft:custom_data\":{lunar:{unclickable:true,copy_to_clipboard:\"lunarclient.com\"}}}}}");
        player.performCommand("summon item ~ ~1 ~ {Item:{id:\"minecraft:torch\",Count:1b,components:{\"minecraft:custom_name\":\"OPEN URL\",\"minecraft:custom_data\":{lunar:{unclickable:true,open_url:\"https://lunarclient.com\"}}}}}");
        player.performCommand("summon item ~ ~1 ~ {Item:{id:\"minecraft:book\",Count:1b,components:{\"minecraft:custom_name\":\"SUGGEST COMMAND\",\"minecraft:custom_data\":{lunar:{unclickable:true,suggest_command:\"/apollo\"}}}}}");
        player.performCommand("summon item ~ ~1 ~ {Item:{id:\"minecraft:writable_book\",Count:1b,components:{\"minecraft:custom_name\":\"RUN COMMAND\",\"minecraft:custom_data\":{lunar:{unclickable:true,run_command:\"/apollo\"}}}}}");
        player.performCommand("summon item ~ ~1 ~ {Item:{id:\"minecraft:sponge\",Count:1b,components:{\"minecraft:custom_name\":\"HIDE ITEM TOOLTIP\",\"minecraft:custom_data\":{lunar:{unclickable:true,hide_item_tooltip:true}}}}}");
        player.performCommand("summon item ~ ~1 ~ {Item:{id:\"minecraft:dirt\",Count:1b,components:{\"minecraft:custom_name\":\"HIDE SLOT HIGHTLIGHT\",\"minecraft:custom_data\":{lunar:{unclickable:true,hide_slot_highlight:true}}}}}");
    }

    public void inventoryModuleNMSExample(Player player) {
        Inventory inventory = Bukkit.createInventory(player, 5 * 9);

        ItemStack unclickableItem = ItemUtil.itemWithName(
            Material.STONE,
            ChatColor.RED.toString() + ChatColor.BOLD + "UNCLICKABLE"
        );

        inventory.setItem(10, ItemUtil.addTag(unclickableItem, "unclickable", true));

        ItemStack copyToClipboardItem = ItemUtil.itemWithName(
            Material.PAPER,
            ChatColor.BLUE.toString() + ChatColor.BOLD + "COPY TO CLIPBOARD"
        );

        copyToClipboardItem = ItemUtil.addTag(copyToClipboardItem, "unclickable", true);
        inventory.setItem(12, ItemUtil.addTag(copyToClipboardItem, "copy_to_clipboard", "lunarclient.com"));

        ItemStack openUrlItem = ItemUtil.itemWithName(
            Material.TORCH,
            ChatColor.GOLD.toString() + ChatColor.BOLD + "OPEN URL"
        );

        openUrlItem = ItemUtil.addTag(openUrlItem, "unclickable", true);
        inventory.setItem(14, ItemUtil.addTag(openUrlItem, "open_url", "https://lunarclient.com"));

        ItemStack suggestCommandItem = ItemUtil.itemWithName(
            Material.BOOK,
            ChatColor.GREEN.toString() + ChatColor.BOLD + "SUGGEST COMMAND"
        );

        suggestCommandItem = ItemUtil.addTag(suggestCommandItem, "unclickable", true);
        inventory.setItem(16, ItemUtil.addTag(suggestCommandItem, "suggest_command", "/apollo"));

        ItemStack runCommandItem = ItemUtil.itemWithName(
            Material.ENCHANTED_BOOK,
            ChatColor.LIGHT_PURPLE.toString() + ChatColor.BOLD + "RUN COMMAND"
        );

        runCommandItem = ItemUtil.addTag(runCommandItem, "unclickable", true);
        inventory.setItem(29, ItemUtil.addTag(runCommandItem, "run_command", "/apollo"));

        ItemStack hideTooltipItem = ItemUtil.itemWithName(
            Material.SPONGE,
            ChatColor.GRAY.toString() + ChatColor.BOLD + "HIDE ITEM TOOLTIP"
        );

        hideTooltipItem = ItemUtil.addTag(hideTooltipItem, "unclickable", true);
        inventory.setItem(31, ItemUtil.addTag(hideTooltipItem, "hide_item_tooltip", true));

        ItemStack hideHighlightItem = ItemUtil.itemWithName(
            Material.DIRT,
            ChatColor.DARK_GRAY.toString() + ChatColor.BOLD + "HIDE SLOT HIGHTLIGHT"
        );

        hideHighlightItem = ItemUtil.addTag(hideHighlightItem, "unclickable", true);
        inventory.setItem(33, ItemUtil.addTag(hideHighlightItem, "hide_slot_highlight", true));

        player.openInventory(inventory);
    }

    public void customDurabilityExample(Player player) {
        if (this.isOneEight()) {
            this.customDurabilityNMSExample(player);
        } else {
            this.customDurabilityCommandExample(player);
        }
    }

    public void customDurabilityCommandExample(Player player) {
        player.performCommand("give @s minecraft:diamond_chestplate[minecraft:custom_data={lunar:{max_durability:5000,durability:4200}}] 1");
        player.performCommand("give @s minecraft:diamond_sword[minecraft:damage=400,minecraft:custom_data={lunar:{max_durability:5000}}] 1");
    }

    public void customDurabilityNMSExample(Player player) {
        ItemStack chestplate = ItemUtil.itemWithName(
            Material.DIAMOND_CHESTPLATE,
            ChatColor.AQUA.toString() + ChatColor.BOLD + "CUSTOM DURABILITY"
        );

        chestplate = ItemUtil.addTag(chestplate, "max_durability", 5000);
        chestplate = ItemUtil.addTag(chestplate, "durability", 5000);

        ItemStack sword = ItemUtil.itemWithName(
            Material.DIAMOND_SWORD,
            ChatColor.GREEN.toString() + ChatColor.BOLD + "DERIVED DURABILITY"
        );

        sword = ItemUtil.addTag(sword, "max_durability", 5000);

        player.getInventory().addItem(chestplate, sword);
    }

    @EventHandler(ignoreCancelled = true)
    public void onCustomDurabilityItemDamage(PlayerItemDamageEvent event) {
        ItemStack item = event.getItem();
        int maxDurability = ItemUtil.getIntTag(item, "max_durability", -1);

        // Items without a valid tag keep their vanilla durability
        if (maxDurability < 1) {
            return;
        }

        int durability = ItemUtil.getIntTag(item, "durability", -1);

        if (durability == -1) {
            // Derived durability: scale the damage so the item lasts for max_durability uses
            double damage = event.getDamage() * (double) item.getType().getMaxDurability() / maxDurability;
            int wholeDamage = (int) damage;
            boolean roundUp = ThreadLocalRandom.current().nextDouble() < damage - wholeDamage;

            event.setDamage(roundUp ? wholeDamage + 1 : wholeDamage);
            return;
        }

        // Exact durability: the tag counts down instead of the vanilla damage
        int remaining = durability - event.getDamage();
        if (remaining < 0) {
            // Out of durability, let vanilla break the item
            event.setDamage(item.getType().getMaxDurability() + 1);
            return;
        }

        event.setCancelled(true);
        ItemUtil.setIntTag(item, "durability", remaining);
    }

    public abstract void displayMenuLayoutExample(Player viewer);

    public abstract void displayHubLayoutExample(Player viewer);

    public abstract void displayMinigameLayoutExample(Player viewer);

    public abstract void displayStaffLayoutExample(Player viewer);

    public abstract void removeInventoryButtonExample(Player viewer);

    public abstract void updateInventoryButtonExample(Player viewer);

    public abstract void resetInventoryButtonsExample(Player viewer);

}
