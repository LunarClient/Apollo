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

/**
 * Make the sprinting and sneaking keys toggleable instead of needing to be held down.
 *
 * @since 1.0.0
 */
public final class ModToggleSneak {

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> ENABLED = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "enabled").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> TOGGLE_SPRINT = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "toggle-sprint").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.3.0
     */
    public static final SimpleOption<Boolean> ALWAYS_SPRINT = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "always-sprint").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.1.9
     */
    public static final SimpleOption<Boolean> SPRINT_KEYBIND_OVERRIDE = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "sprint-keybind-override").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> TOGGLE_SNEAK = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "toggle-sneak").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.1.9
     */
    public static final SimpleOption<Boolean> SNEAK_KEYBIND_OVERRIDE = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "sneak-keybind-override").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> TOGGLE_SNEAK_CONTAINER = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "toggle-sneak-container").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> DOUBLE_TAP = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "double-tap").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final SimpleOption<Boolean> FLY_BOOST = SimpleOption.<Boolean>builder()
        .node("toggle-sneak", "fly-boost").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    /**
     * Use a separate keybind for fly boost, allowing you to fly normally, and hold the keybind to fly faster.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> ENABLE_FLY_BOOST_KEYBIND = SimpleOption.<Boolean>builder()
        .comment("Use a separate keybind for fly boost, allowing you to fly normally, and hold the keybind to fly faster.")
        .node("toggle-sneak", "enable-fly-boost-keybind").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * Change the fly boost keybind to toggle on and off when pressed, instead of needing to hold it.
     *
     * @since %release_version%
     */
    public static final SimpleOption<Boolean> TOGGLE_FLY_BOOST = SimpleOption.<Boolean>builder()
        .comment("Change the fly boost keybind to toggle on and off when pressed, instead of needing to hold it.")
        .node("toggle-sneak", "toggle-fly-boost").type(TypeToken.get(Boolean.class))
        .defaultValue(false)
        .notifyClient()
        .build();

    /**
     * No documentation available.
     *
     * @since 1.0.0
     */
    public static final NumberOption<Integer> FLY_BOOST_AMOUNT = NumberOption.<Integer>number()
        .node("toggle-sneak", "fly-boost-amount").type(TypeToken.get(Integer.class))
        .min(2).max(8)
        .defaultValue(4)
        .notifyClient()
        .build();

    /**
     * Limits fly boost to Creative and Spectator. Turn off to use it in any mode where you can fly.
     *
     * @since 1.3.0
     */
    public static final SimpleOption<Boolean> RESTRICT_FLY_BOOST = SimpleOption.<Boolean>builder()
        .comment("Limits fly boost to Creative and Spectator. Turn off to use it in any mode where you can fly.")
        .node("toggle-sneak", "restrict-fly-boost").type(TypeToken.get(Boolean.class))
        .defaultValue(true)
        .notifyClient()
        .build();

    private ModToggleSneak() {
    }

}
