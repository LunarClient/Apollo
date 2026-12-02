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
package com.lunarclient.apollo.example.util;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public final class ItemUtil {

    public static ItemStack itemWithName(Material material, String name) {
        ItemStack item = new ItemStack(material);

        ItemMeta itemMeta = item.getItemMeta();
        itemMeta.setDisplayName(name);

        item.setItemMeta(itemMeta);
        return item;
    }

    public static ItemStack addTag(ItemStack item, String key, Object value) {
        // net.minecraft.server.v1_8_R3.ItemStack nmsItem = CraftItemStack.asNMSCopy(item);
        // NBTTagCompound tag = nmsItem.hasTag() ? nmsItem.getTag() : new NBTTagCompound();
        //
        // NBTTagCompound lunarTag = tag.getCompound("lunar");
        // if (lunarTag == null) {
        // lunarTag = new NBTTagCompound();
        // }
        //
        // if (value instanceof Integer) {
        // lunarTag.setInt(key, (Integer) value);
        // } else if (value instanceof Double) {
        // lunarTag.setDouble(key, (Double) value);
        // } else if (value instanceof Float) {
        // lunarTag.setFloat(key, (Float) value);
        // } else if (value instanceof Boolean) {
        // lunarTag.setBoolean(key, (Boolean) value);
        // } else if (value instanceof String) {
        // lunarTag.setString(key, (String) value);
        // }
        //
        // tag.set("lunar", lunarTag);
        // nmsItem.setTag(tag);
        //
        // return CraftItemStack.asBukkitCopy(nmsItem);
        return item;
    }

    public static int getIntTag(ItemStack item, String key, int fallback) {
        // NBTTagCompound tag = tag(item);
        // if (tag == null) {
        // return fallback;
        // }
        //
        // NBTTagCompound lunarTag = tag.getCompound("lunar");
        //
        // // 99 matches any numeric tag
        // return lunarTag.hasKeyOfType(key, 99) ? lunarTag.getInt(key) : fallback;
        return fallback;
    }

    public static void setIntTag(ItemStack item, String key, int value) {
        // NBTTagCompound tag = tag(item);
        // if (tag == null) {
        // return;
        // }
        //
        // // Items created from the same Bukkit ItemStack share their "lunar" tag, so the change is made on a copy
        // NBTTagCompound lunarTag = (NBTTagCompound) tag.getCompound("lunar").clone();
        // lunarTag.setInt(key, value);
        // tag.set("lunar", lunarTag);
    }

    // private static final Field HANDLE = handleField();
    //
    // // The tag of the server's own item, null if the item has no "lunar" tag
    // private static NBTTagCompound tag(ItemStack item) {
    // if (!(item instanceof CraftItemStack)) {
    // return null;
    // }
    //
    // try {
    // net.minecraft.server.v1_8_R3.ItemStack nmsItem = (net.minecraft.server.v1_8_R3.ItemStack) HANDLE.get(item);
    // if (nmsItem == null || !nmsItem.hasTag() || !nmsItem.getTag().hasKeyOfType("lunar", 10)) {
    // return null;
    // }
    //
    // return nmsItem.getTag();
    // } catch (IllegalAccessException e) {
    // return null;
    // }
    // }
    //
    // private static Field handleField() {
    // try {
    // Field field = CraftItemStack.class.getDeclaredField("handle");
    // field.setAccessible(true);
    // return field;
    // } catch (NoSuchFieldException e) {
    // throw new IllegalStateException(e);
    // }
    // }

    private ItemUtil() {
    }

}
