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
package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;
import java.awt.Color;

/**
 * Displays information about the armor you have equipped and the item you are holding on the HUD.
 *
 * @since 1.0.0
 */
public final class ModArmorstatus {

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> ENABLED = SimpleOption.<Boolean>builder()
        .node("armorstatus", "enabled").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> MOVE_ARMOR_INDIVIDUALLY = SimpleOption.<Boolean>builder()
        .node("armorstatus", "move-armor-individually").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.3.0
     */
    public static final SimpleOption<Boolean> VANILLA_MODE = SimpleOption.<Boolean>builder()
        .node("armorstatus", "vanilla-mode").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.3.0
     */
    public static final SimpleOption<Boolean> HOTBAR_ANCHOR = SimpleOption.<Boolean>builder()
        .node("armorstatus", "hotbar-anchor").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> VANILLA_ROUNDED_CORNERS = SimpleOption.<Boolean>builder()
        .node("armorstatus", "vanilla-rounded-corners").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.3.0
     */
    public static final SimpleOption<Boolean> HIDE_EMPTY_SLOTS = SimpleOption.<Boolean>builder()
        .node("armorstatus", "hide-empty-slots").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> ITEM_NAME = SimpleOption.<Boolean>builder()
        .node("armorstatus", "item-name").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> ITEM_COUNT = SimpleOption.<Boolean>builder()
        .node("armorstatus", "item-count").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> SHOW_WHILE_TYPING = SimpleOption.<Boolean>builder()
        .node("armorstatus", "show-while-typing").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * Adds a shadow to text.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> TEXT_SHADOW = SimpleOption.<Boolean>builder()
        .comment("Adds a shadow to text")
        .node("armorstatus", "text-shadow").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.2.8
     */
    public static final SimpleOption<Boolean> BACKGROUND = SimpleOption.<Boolean>builder()
        .node("armorstatus", "background").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.2.8
     */
    public static final SimpleOption<Color> BACKGROUND_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "background-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(0, 0, 0, 111))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.2.8
     */
    public static final SimpleOption<Boolean> BORDER = SimpleOption.<Boolean>builder()
        .node("armorstatus", "border").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.2.8
     */
    public static final NumberOption<Float> BORDER_THICKNESS = NumberOption.<Float>number()
        .node("armorstatus", "border-thickness").type(TypeToken.get(Float.class))
        .min(0.5F).max(3.0F)
        .defaultValue(0.5F)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.2.8
     */
    public static final SimpleOption<Color> BORDER_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "border-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(0, 0, 0, 159))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.3.0
     */
    public static final SimpleOption<Boolean> ROUNDED_CORNERS = SimpleOption.<Boolean>builder()
        .node("armorstatus", "rounded-corners").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final NumberOption<Float> SCALE = NumberOption.<Float>number()
        .node("armorstatus", "scale").type(TypeToken.get(Float.class))
        .min(0.25F).max(5.0F)
        .defaultValue(1.0F)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> DAMAGE_OVERLAY = SimpleOption.<Boolean>builder()
        .node("armorstatus", "damage-overlay").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.3.0
     */
    public static final SimpleOption<Boolean> LOW_DURABILITY_INDICATOR = SimpleOption.<Boolean>builder()
        .node("armorstatus", "low-durability-indicator").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.3.0
     */
    public static final NumberOption<Integer> LOW_DURABILITY_THRESHOLD = NumberOption.<Integer>number()
        .node("armorstatus", "low-durability-threshold").type(TypeToken.get(Integer.class))
        .min(1).max(100)
        .defaultValue(10)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> ITEM_DAMAGE = SimpleOption.<Boolean>builder()
        .node("armorstatus", "item-damage").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> ARMOR_DAMAGE = SimpleOption.<Boolean>builder()
        .node("armorstatus", "armor-damage").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> MAX_DAMAGE = SimpleOption.<Boolean>builder()
        .node("armorstatus", "max-damage").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * Don't show damage value on items that are unbreakable.
     *
     * @since 1.1.9
     */
    public static final SimpleOption<Boolean> HIDE_UNBREAKABLE_DURABILITY = SimpleOption.<Boolean>builder()
        .comment("Don't show damage value on items that are unbreakable")
        .node("armorstatus", "hide-unbreakable-durability").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * Show a subtitle when an item's remaining durability is critically low.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> BREAK_ALERT_SUBTITLE = SimpleOption.<Boolean>builder()
        .comment("Show a subtitle when an item's remaining durability is critically low")
        .node("armorstatus", "break-alert-subtitle").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * How long the break alert subtitle stays on screen, in seconds.
     *
     * @since %release_version%
     */
    public static final NumberOption<Float> BREAK_ALERT_DURATION = NumberOption.<Float>number()
        .comment("How long the break alert subtitle stays on screen, in seconds")
        .node("armorstatus", "break-alert-duration").type(TypeToken.get(Float.class))
        .min(0.5F).max(10.0F)
        .defaultValue(2.0F)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final NumberOption<Float> BREAK_ALERT_SCALE = NumberOption.<Float>number()
        .node("armorstatus", "break-alert-scale").type(TypeToken.get(Float.class))
        .min(0.5F).max(3.0F)
        .defaultValue(1.0F)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Color> BREAK_ALERT_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "break-alert-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(255, 255, 85))
        .notifyClient()
        .build();

    /**
     * Only show break alerts for armor slots, not for held items.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> BREAK_ALERT_ARMOR_ONLY = SimpleOption.<Boolean>builder()
        .comment("Only show break alerts for armor slots, not for held items")
        .node("armorstatus", "break-alert-armor-only").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * Alert when an item's remaining durability drops below this percentage.
     *
     * @since %release_version%
     */
    public static final NumberOption<Integer> BREAK_ALERT_THRESHOLD = NumberOption.<Integer>number()
        .comment("Alert when an item's remaining durability drops below this percentage")
        .node("armorstatus", "break-alert-threshold").type(TypeToken.get(Integer.class))
        .min(1).max(100)
        .defaultValue(10)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Color> NAME_TEXT_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "name-text-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(255, 255, 255))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Color> HIGHEST_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "highest-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(255, 255, 255))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Color> HIGH_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "high-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(85, 255, 85))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Color> MEDIUM_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "medium-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(255, 255, 85))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Color> MEDIUM_LOW_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "medium-low-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(255, 170, 0))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Color> LOW_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "low-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(255, 85, 85))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Color> LOWEST_COLOR = SimpleOption.<Color>builder()
        .node("armorstatus", "lowest-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(170, 0, 0))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> STATIC_DAMAGE_COLORS = SimpleOption.<Boolean>builder()
        .node("armorstatus", "static-damage-colors").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    private ModArmorstatus() {
    }

}
