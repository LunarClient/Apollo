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
package com.lunarclient.apollo.mods;

import com.lunarclient.apollo.mods.impl.Mod2dItems;
import com.lunarclient.apollo.mods.impl.Mod3dSkins;
import com.lunarclient.apollo.mods.impl.ModActionBar;
import com.lunarclient.apollo.mods.impl.ModAfkTimer;
import com.lunarclient.apollo.mods.impl.ModArmorstatus;
import com.lunarclient.apollo.mods.impl.ModAttackIndicator;
import com.lunarclient.apollo.mods.impl.ModAudioSubtitles;
import com.lunarclient.apollo.mods.impl.ModAutoTextActions;
import com.lunarclient.apollo.mods.impl.ModAutoTextHotkey;
import com.lunarclient.apollo.mods.impl.ModBlockOutline;
import com.lunarclient.apollo.mods.impl.ModBossbar;
import com.lunarclient.apollo.mods.impl.ModChat;
import com.lunarclient.apollo.mods.impl.ModChunkBorders;
import com.lunarclient.apollo.mods.impl.ModClock;
import com.lunarclient.apollo.mods.impl.ModColorSaturation;
import com.lunarclient.apollo.mods.impl.ModCombo;
import com.lunarclient.apollo.mods.impl.ModCooldowns;
import com.lunarclient.apollo.mods.impl.ModCoordinates;
import com.lunarclient.apollo.mods.impl.ModCps;
import com.lunarclient.apollo.mods.impl.ModCrosshair;
import com.lunarclient.apollo.mods.impl.ModCustomSkies;
import com.lunarclient.apollo.mods.impl.ModDamageTint;
import com.lunarclient.apollo.mods.impl.ModDayCounter;
import com.lunarclient.apollo.mods.impl.ModDirectionHud;
import com.lunarclient.apollo.mods.impl.ModF3Display;
import com.lunarclient.apollo.mods.impl.ModFog;
import com.lunarclient.apollo.mods.impl.ModFov;
import com.lunarclient.apollo.mods.impl.ModFps;
import com.lunarclient.apollo.mods.impl.ModFreelook;
import com.lunarclient.apollo.mods.impl.ModGlintColorizer;
import com.lunarclient.apollo.mods.impl.ModGuiScale;
import com.lunarclient.apollo.mods.impl.ModHeightLimit;
import com.lunarclient.apollo.mods.impl.ModHitColor;
import com.lunarclient.apollo.mods.impl.ModHitbox;
import com.lunarclient.apollo.mods.impl.ModHorseStats;
import com.lunarclient.apollo.mods.impl.ModHurtCam;
import com.lunarclient.apollo.mods.impl.ModHypixelBedwars;
import com.lunarclient.apollo.mods.impl.ModHypixelMod;
import com.lunarclient.apollo.mods.impl.ModHypixelStats;
import com.lunarclient.apollo.mods.impl.ModInventoryMod;
import com.lunarclient.apollo.mods.impl.ModItemCounter;
import com.lunarclient.apollo.mods.impl.ModItemCustomizer;
import com.lunarclient.apollo.mods.impl.ModItemPhysics;
import com.lunarclient.apollo.mods.impl.ModItemTracker;
import com.lunarclient.apollo.mods.impl.ModKeystrokes;
import com.lunarclient.apollo.mods.impl.ModKillSounds;
import com.lunarclient.apollo.mods.impl.ModKnockbackTrainer;
import com.lunarclient.apollo.mods.impl.ModLightOverlay;
import com.lunarclient.apollo.mods.impl.ModLighting;
import com.lunarclient.apollo.mods.impl.ModLocatorBar;
import com.lunarclient.apollo.mods.impl.ModMarkers;
import com.lunarclient.apollo.mods.impl.ModMediaPlayer;
import com.lunarclient.apollo.mods.impl.ModMemory;
import com.lunarclient.apollo.mods.impl.ModMenuBlur;
import com.lunarclient.apollo.mods.impl.ModMinimap;
import com.lunarclient.apollo.mods.impl.ModMobSize;
import com.lunarclient.apollo.mods.impl.ModMomentum;
import com.lunarclient.apollo.mods.impl.ModMotionBlur;
import com.lunarclient.apollo.mods.impl.ModMumbleLink;
import com.lunarclient.apollo.mods.impl.ModNametag;
import com.lunarclient.apollo.mods.impl.ModNeu;
import com.lunarclient.apollo.mods.impl.ModNickHider;
import com.lunarclient.apollo.mods.impl.ModOneSevenVisuals;
import com.lunarclient.apollo.mods.impl.ModOverlayMod;
import com.lunarclient.apollo.mods.impl.ModPackDisplay;
import com.lunarclient.apollo.mods.impl.ModPackOrganizer;
import com.lunarclient.apollo.mods.impl.ModPanoramaMaker;
import com.lunarclient.apollo.mods.impl.ModParticleChanger;
import com.lunarclient.apollo.mods.impl.ModPing;
import com.lunarclient.apollo.mods.impl.ModPlaytime;
import com.lunarclient.apollo.mods.impl.ModPotionCounter;
import com.lunarclient.apollo.mods.impl.ModPotionEffects;
import com.lunarclient.apollo.mods.impl.ModPvpInfo;
import com.lunarclient.apollo.mods.impl.ModQuickplay;
import com.lunarclient.apollo.mods.impl.ModRadio;
import com.lunarclient.apollo.mods.impl.ModReachDisplay;
import com.lunarclient.apollo.mods.impl.ModReplaymod;
import com.lunarclient.apollo.mods.impl.ModRewind;
import com.lunarclient.apollo.mods.impl.ModSaturation;
import com.lunarclient.apollo.mods.impl.ModSba;
import com.lunarclient.apollo.mods.impl.ModScoreboard;
import com.lunarclient.apollo.mods.impl.ModScreenshot;
import com.lunarclient.apollo.mods.impl.ModScrollableTooltips;
import com.lunarclient.apollo.mods.impl.ModServerAddress;
import com.lunarclient.apollo.mods.impl.ModServerBorders;
import com.lunarclient.apollo.mods.impl.ModServerCommandConfig;
import com.lunarclient.apollo.mods.impl.ModServerCustomNameplate;
import com.lunarclient.apollo.mods.impl.ModServerHolograms;
import com.lunarclient.apollo.mods.impl.ModShields;
import com.lunarclient.apollo.mods.impl.ModShinyPots;
import com.lunarclient.apollo.mods.impl.ModShulkerPreview;
import com.lunarclient.apollo.mods.impl.ModSkyblock;
import com.lunarclient.apollo.mods.impl.ModSnaplook;
import com.lunarclient.apollo.mods.impl.ModSoundChanger;
import com.lunarclient.apollo.mods.impl.ModSpeclook;
import com.lunarclient.apollo.mods.impl.ModStickyNotes;
import com.lunarclient.apollo.mods.impl.ModStopwatch;
import com.lunarclient.apollo.mods.impl.ModTab;
import com.lunarclient.apollo.mods.impl.ModTeamView;
import com.lunarclient.apollo.mods.impl.ModTierTagger;
import com.lunarclient.apollo.mods.impl.ModTimeChanger;
import com.lunarclient.apollo.mods.impl.ModTitles;
import com.lunarclient.apollo.mods.impl.ModTntCountdown;
import com.lunarclient.apollo.mods.impl.ModToggleSneak;
import com.lunarclient.apollo.mods.impl.ModTooltipPreview;
import com.lunarclient.apollo.mods.impl.ModTotemCounter;
import com.lunarclient.apollo.mods.impl.ModUhcOverlay;
import com.lunarclient.apollo.mods.impl.ModViewAngles;
import com.lunarclient.apollo.mods.impl.ModWaila;
import com.lunarclient.apollo.mods.impl.ModWaypoints;
import com.lunarclient.apollo.mods.impl.ModWeatherChanger;
import com.lunarclient.apollo.mods.impl.ModWorldeditCui;
import com.lunarclient.apollo.mods.impl.ModZoom;
import java.util.Arrays;
import java.util.List;

/**
 * Mod container.
 *
 * @since 1.0.0
 */
public final class Mods {

    /**
     * List of all current mod classes.
     *
     * @since 1.0.0
     */
    public static final List<Class<?>> ALL_MODS = Arrays.asList(
            ModReplaymod.class,
            ModOneSevenVisuals.class,
            ModFps.class,
            ModCps.class,
            ModViewAngles.class,
            ModToggleSneak.class,
            ModZoom.class,
            ModHypixelMod.class,
            ModHypixelBedwars.class,
            ModHeightLimit.class,
            ModQuickplay.class,
            ModArmorstatus.class,
            ModKeystrokes.class,
            ModCoordinates.class,
            ModDayCounter.class,
            ModCrosshair.class,
            ModAttackIndicator.class,
            ModPotionEffects.class,
            ModDirectionHud.class,
            ModWaypoints.class,
            ModHitColor.class,
            ModScoreboard.class,
            ModTitles.class,
            ModItemCounter.class,
            ModPotionCounter.class,
            ModPing.class,
            ModMotionBlur.class,
            ModPackOrganizer.class,
            ModChat.class,
            ModTab.class,
            ModNametag.class,
            ModTooltipPreview.class,
            ModScrollableTooltips.class,
            ModItemCustomizer.class,
            ModParticleChanger.class,
            ModNickHider.class,
            ModCooldowns.class,
            ModWorldeditCui.class,
            ModClock.class,
            ModStopwatch.class,
            ModPlaytime.class,
            ModAfkTimer.class,
            ModMemory.class,
            ModCombo.class,
            ModReachDisplay.class,
            ModTimeChanger.class,
            ModCustomSkies.class,
            ModServerAddress.class,
            ModSaturation.class,
            ModColorSaturation.class,
            ModItemPhysics.class,
            ModTntCountdown.class,
            ModItemTracker.class,
            ModShinyPots.class,
            Mod3dSkins.class,
            ModGlintColorizer.class,
            ModMomentum.class,
            ModBlockOutline.class,
            ModScreenshot.class,
            ModFov.class,
            ModFog.class,
            ModAutoTextHotkey.class,
            ModAutoTextActions.class,
            ModMumbleLink.class,
            ModTotemCounter.class,
            Mod2dItems.class,
            ModBossbar.class,
            ModFreelook.class,
            ModSpeclook.class,
            ModPvpInfo.class,
            ModRewind.class,
            ModMarkers.class,
            ModSnaplook.class,
            ModTeamView.class,
            ModPackDisplay.class,
            ModMenuBlur.class,
            ModMinimap.class,
            ModHitbox.class,
            ModLighting.class,
            ModWeatherChanger.class,
            ModChunkBorders.class,
            ModSoundChanger.class,
            ModWaila.class,
            ModKnockbackTrainer.class,
            ModHypixelStats.class,
            ModHurtCam.class,
            ModTierTagger.class,
            ModDamageTint.class,
            ModMobSize.class,
            ModSkyblock.class,
            ModHorseStats.class,
            ModOverlayMod.class,
            ModAudioSubtitles.class,
            ModActionBar.class,
            ModShields.class,
            ModLightOverlay.class,
            ModKillSounds.class,
            ModInventoryMod.class,
            ModF3Display.class,
            ModStickyNotes.class,
            ModLocatorBar.class,
            ModGuiScale.class,
            ModRadio.class,
            ModMediaPlayer.class,
            ModPanoramaMaker.class,
            ModServerHolograms.class,
            ModServerCustomNameplate.class,
            ModServerBorders.class,
            ModServerCommandConfig.class,
            ModUhcOverlay.class,
            ModShulkerPreview.class,
            ModNeu.class,
            ModSba.class
        );

    private Mods() {
    }

}
