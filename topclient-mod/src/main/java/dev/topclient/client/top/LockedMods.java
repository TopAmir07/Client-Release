package dev.topclient.client.top;

import dev.topclient.client.gui.model.GuiModule;
import dev.topclient.client.gui.model.GuiSetting;

import java.util.ArrayList;
import java.util.List;

/** Planned integrations are visible but deliberately locked until their implementation is real. */
final class LockedMods {
	private LockedMods() {}

	private record Locked(String id, String name, String description) implements GuiModule {
		@Override public boolean enabled() { return false; }
		@Override public void setEnabled(boolean on) { }
		@Override public boolean toggleable() { return false; }
		@Override public List<GuiSetting> settings() { return List.of(); }
	}

	private static void add(List<GuiModule> out, String id, String name, String description) {
		out.add(new Locked("locked:" + id, name, description));
	}

	static List<GuiModule> all() {
		List<GuiModule> out = new ArrayList<>();
		// Existing planned entries
		add(out, "replay", "Replay", "A full match replay system is not implemented yet.");
		add(out, "hitcolor", "Hit Colour", "Custom hit feedback colours are not implemented yet.");

		// HUD & Anzeigen
		add(out, "packdisplay", "Pack Display", "Displays the active resource pack; planned.");
		add(out, "inventoryhud", "Inventory HUD", "Movable inventory preview; planned.");
		add(out, "actionbar", "Action Bar", "Custom action-bar controls; planned.");
		add(out, "locatorbar", "Locator Bar", "Custom locator-bar display; planned.");
		add(out, "stickynotes", "Sticky Notes", "In-game notes pinned to the HUD; planned.");
		add(out, "itemtracker", "Item Tracker", "Tracks selected item changes; planned.");
		add(out, "potioncounter", "Potion Counter", "Counts selected potion items; planned.");
		add(out, "cooldowns", "Cooldowns", "Item cooldown HUD; planned.");
		add(out, "tiertagger", "Tier Tagger", "Tier labels where supported; planned.");
		add(out, "tabeditor", "Tab Editor", "Custom player-list layout; planned.");
		add(out, "teamview", "Team View", "Configurable teammate display; planned.");
		add(out, "pvpinfo", "PvP Info", "Expanded PvP session information; planned.");

		// PvP & Visuals
		add(out, "damagetint", "Damage Tint", "Custom damage screen tint; planned.");
		add(out, "hitbox", "Hitbox", "Visual hitbox overlay; planned.");
		add(out, "glintcolorizer", "Glint Colorizer", "Custom enchantment glint colours; planned.");
		add(out, "shinypots", "Shiny Pots", "Potion bottle visual effect; planned.");
		add(out, "2ditems", "2D Items", "Alternative dropped-item rendering; planned.");
		add(out, "3dskins", "3D Skins", "Additional player-skin rendering; planned.");
		add(out, "viewangles", "View Angles", "View-angle indicators; planned.");
		add(out, "speclook", "Speclook", "Spectator camera helper; planned.");
		add(out, "fovchanger", "FOV Changer", "Expanded FOV presets; planned.");
		add(out, "menublur", "Menu Blur", "Background blur for menus; planned.");
		add(out, "fogcustomizer", "Fog Customizer", "Expanded fog presets; planned.");
		add(out, "knockbacktrainer", "Knockback Trainer", "Practice feedback overlay; planned.");
		add(out, "tntcountdown", "TNT Countdown", "Nearby TNT countdown display; planned.");

		// Utility, Audio & Server-Mods
		add(out, "worldeditcui", "WorldEdit CUI", "WorldEdit selection overlay; requires compatible server support.");
		add(out, "chunkborders", "Chunk Borders", "Chunk-boundary overlay; planned.");
		add(out, "waila", "WAILA", "Block and entity information overlay; planned.");
		add(out, "mobsize", "Mob Size", "Displays mob size information; planned.");
		add(out, "scrollabletooltips", "Scrollable Tooltips", "Scrollable item tooltips; planned.");
		add(out, "itemcustomizer", "Item Customizer", "Client-side item display customization; planned.");
		add(out, "momentum", "Momentum", "Movement statistics display; planned.");
		add(out, "screenshotuploader", "Screenshot Uploader", "Needs a configured upload provider; not available yet.");
		add(out, "nickhider", "Nick Hider", "Local name-hiding options; planned.");
		add(out, "autotexthotkey", "Auto Text Hotkey", "Hotkey text insertion; planned.");
		add(out, "autotextactions", "Auto Text Actions", "Configurable text actions; planned.");
		add(out, "radio", "Radio", "In-game radio player; planned.");
		add(out, "mediaplayer", "Media Player", "In-game media controls; planned.");
		add(out, "audiosubtitles", "Audio Subtitles", "Sound-event captions; planned.");
		add(out, "killsounds", "Kill Sounds", "Custom local kill sound effects; planned.");
		add(out, "mumblelink", "Mumble Link", "Requires Mumble positional-audio integration; planned.");
		add(out, "hypixelmods", "Hypixel Mods", "Server-specific features; requires Hypixel compatibility work.");
		add(out, "hypixelstats", "Hypixel Stats", "Requires a supported stats API; not available yet.");
		add(out, "hypixelquickplay", "Hypixel Quickplay", "Server-specific quickplay integration; planned.");
		add(out, "hypixelskyblock", "Hypixel Skyblock", "Server-specific Skyblock integration; planned.");
		return List.copyOf(out);
	}
}
