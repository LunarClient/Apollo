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
 * Shows how long you have been inactive.
 *
 * @since %release_version%
 */
public final class ModAfkTimer {

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> ENABLED = SimpleOption.<Boolean>builder()
        .node("afk-timer", "enabled").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> SHOW_HUD = SimpleOption.<Boolean>builder()
        .node("afk-timer", "show-hud").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final NumberOption<Float> SCALE = NumberOption.<Float>number()
        .node("afk-timer", "scale").type(TypeToken.get(Float.class))
        .min(0.25F).max(5.0F)
        .defaultValue(1.0F)
        .notifyClient()
        .build();

    /**
     * Only show the timer once you are AFK.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> AFK_HIDE_WHEN_ACTIVE = SimpleOption.<Boolean>builder()
        .comment("Only show the timer once you are AFK")
        .node("afk-timer", "afk-hide-when-active").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * How long you have to be idle before the timer starts counting.
     *
     * @since %release_version%
     */
    public static final NumberOption<Integer> AFK_THRESHOLD = NumberOption.<Integer>number()
        .comment("How long you have to be idle before the timer starts counting")
        .node("afk-timer", "afk-threshold").type(TypeToken.get(Integer.class))
        .min(5).max(600)
        .defaultValue(30)
        .notifyClient()
        .build();

    /**
     * Show friends you are Away while you are AFK. Only changes your status when you are Online.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> AFK_AUTO_AWAY = SimpleOption.<Boolean>builder()
        .comment("Show friends you are Away while you are AFK. Only changes your status when you are Online")
        .node("afk-timer", "afk-auto-away").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * Show a notification once you have been AFK for a while.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> AFK_ALERT = SimpleOption.<Boolean>builder()
        .comment("Show a notification once you have been AFK for a while")
        .node("afk-timer", "afk-alert").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * How long you have to be AFK before the alert.
     *
     * @since %release_version%
     */
    public static final NumberOption<Integer> AFK_ALERT_MINUTES = NumberOption.<Integer>number()
        .comment("How long you have to be AFK before the alert")
        .node("afk-timer", "afk-alert-minutes").type(TypeToken.get(Integer.class))
        .min(1).max(120)
        .defaultValue(1)
        .notifyClient()
        .build();

    /**
     * Play AFK music while you are AFK, and stop it when you are back. Adjust the volume with the Jukebox slider.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> AFK_ALERT_MUSIC = SimpleOption.<Boolean>builder()
        .comment("Play AFK music while you are AFK, and stop it when you are back. Adjust the volume with the Jukebox slider")
        .node("afk-timer", "afk-alert-music").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final NumberOption<Integer> AFK_ALERT_MUSIC_VOLUME = NumberOption.<Integer>number()
        .node("afk-timer", "afk-alert-music-volume").type(TypeToken.get(Integer.class))
        .min(0).max(100)
        .defaultValue(50)
        .notifyClient()
        .build();

    /**
     * Play a sound and count your hits and hearts lost while AFK.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> AFK_HURT_ALERT = SimpleOption.<Boolean>builder()
        .comment("Play a sound and count your hits and hearts lost while AFK.")
        .node("afk-timer", "afk-hurt-alert").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * Play a sound when you are kicked or disconnected while AFK.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> AFK_DISCONNECT_ALERT = SimpleOption.<Boolean>builder()
        .comment("Play a sound when you are kicked or disconnected while AFK.")
        .node("afk-timer", "afk-disconnect-alert").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * Keep playing the sound until you press a key or click.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> AFK_DISCONNECT_REPEAT = SimpleOption.<Boolean>builder()
        .comment("Keep playing the sound until you press a key or click")
        .node("afk-timer", "afk-disconnect-repeat").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final NumberOption<Float> AFK_DISCONNECT_REPEAT_SECONDS = NumberOption.<Float>number()
        .node("afk-timer", "afk-disconnect-repeat-seconds").type(TypeToken.get(Float.class))
        .min(0.1F).max(3.0F)
        .defaultValue(2.0F)
        .notifyClient()
        .build();

    /**
     * Adds a shadow to text.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> TEXT_SHADOW = SimpleOption.<Boolean>builder()
        .comment("Adds a shadow to text")
        .node("afk-timer", "text-shadow").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> BRACKETS = SimpleOption.<Boolean>builder()
        .node("afk-timer", "brackets").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Color> BRACKET_COLOR = SimpleOption.<Color>builder()
        .node("afk-timer", "bracket-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(255, 255, 255))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> BACKGROUND = SimpleOption.<Boolean>builder()
        .node("afk-timer", "background").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * If this is disabled the background will change size with the text.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> STATIC_BACKGROUND_WIDTH = SimpleOption.<Boolean>builder()
        .comment("If this is disabled the background will change size with the text.")
        .node("afk-timer", "static-background-width").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * If this is disabled the background will change size with the text.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> STATIC_BACKGROUND_HEIGHT = SimpleOption.<Boolean>builder()
        .comment("If this is disabled the background will change size with the text.")
        .node("afk-timer", "static-background-height").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final NumberOption<Integer> BACKGROUND_WIDTH = NumberOption.<Integer>number()
        .node("afk-timer", "background-width").type(TypeToken.get(Integer.class))
        .min(60).max(120)
        .defaultValue(80)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final NumberOption<Integer> BACKGROUND_HEIGHT = NumberOption.<Integer>number()
        .node("afk-timer", "background-height").type(TypeToken.get(Integer.class))
        .min(10).max(22)
        .defaultValue(18)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> BORDER = SimpleOption.<Boolean>builder()
        .node("afk-timer", "border").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final NumberOption<Float> BORDER_THICKNESS = NumberOption.<Float>number()
        .node("afk-timer", "border-thickness").type(TypeToken.get(Float.class))
        .min(0.5F).max(3.0F)
        .defaultValue(0.5F)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Color> BORDER_COLOR = SimpleOption.<Color>builder()
        .node("afk-timer", "border-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(0, 0, 0, 159))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> ROUNDED_CORNERS = SimpleOption.<Boolean>builder()
        .node("afk-timer", "rounded-corners").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Color> BACKGROUND_COLOR = SimpleOption.<Color>builder()
        .node("afk-timer", "background-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(0, 0, 0, 111))
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Color> TEXT_COLOR = SimpleOption.<Color>builder()
        .node("afk-timer", "text-color").type(TypeToken.get(Color.class))
        .defaultValue(new Color(255, 255, 255))
        .notifyClient()
        .build();

    private ModAfkTimer() {
    }

}
