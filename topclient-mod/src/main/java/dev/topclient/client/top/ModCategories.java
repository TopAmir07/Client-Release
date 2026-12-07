package dev.topclient.client.top;

import dev.topclient.client.gui.model.GuiModule;

import java.util.HashMap;
import java.util.Map;

/** Three user-facing groups for the Lunar-style TopClient mod menu. */
public final class ModCategories {
	private ModCategories() {
	}

	public static final String HUD = "HUD & Anzeigen";
	public static final String PVP = "PvP & Visuals";
	public static final String UTILITY = "Utility & Server-Mods";

	// Compatibility aliases for older menu integrations.
	public static final String PERFORMANCE = UTILITY, VISUALS = PVP, INFORMATION = HUD,
			ANIMATIONS = PVP, MISC = UTILITY;
	public static final String[] ALL = {HUD, PVP, UTILITY};

	private static final Map<String, String> MAP = new HashMap<>();
	private static final java.util.Set<String> NEW = new java.util.HashSet<>();

	private static void put(String category, String... ids) {
		for (String id : ids) {
			MAP.put(id, category);
		}
	}

	static {
		put(HUD, "clover:fps", "clover:cps", "clover:ping", "clover:coords", "clover:direction", "clover:compassbar",
				"clover:clock", "clover:analogclock", "clover:date", "clover:memory", "clover:worldtime", "clover:daycycle",
				"clover:biome", "clover:keystrokes", "clover:armor", "clover:itemcount", "clover:helditem", "clover:potions",
				"clover:saturation", "clover:scoreboard", "clover:server", "clover:playtime", "clover:session", "clover:speed",
				"clover:players", "clover:day", "clover:fpsgraph", "clover:spotify", "core:HUD", "clover:togglestatus",
				"clover:bossbar", "clover:tablist", "clover:hotbar", "clover:crosshairedit", "clover:deathcoords",
				"clover:nethercoords", "clover:pickups", "clover:movement", "clover:weather", "clover:lightlevel",
				"clover:ylevel", "clover:chunk", "clover:facing", "clover:xp", "clover:dimension", "clover:invspace",
				"clover:entities", "clover:nearby", "clover:tps", "clover:sessionstats");

		put(PVP, "clover:combo", "clover:reach", "clover:kills", "clover:totems", "clover:arrows", "clover:durability",
				"clover:lowhealth", "clover:health", "clover:hits", "clover:damageindicator", "clover:zoom", "clover:freelook",
				"clover:blockoutline", "clover:crosshair", "clover:motionblur", "clover:timechanger", "clover:colorboost",
				"clover:nametags", "clover:nohurtcam", "clover:totemparticles", "clover:slothighlights", "group:visuals",
				"clover:weatherchanger", "clover:particles", "clover:fullbright", "clover:fog", "clover:lowoverlays",
				"clover:hitcolor", "locked:hitcolor", "clover:handpos", "clover:waypoints", "clover:minimap",
				"clover:itemphysics", "clover:capephysics", "clover:oldanimations", "locked:oldanimations");

		put(UTILITY, "clover:performance", "clover:entityculling", "clover:fastchat", "clover:togglesprint", "core:Sprint",
				"clover:stopwatch", "clover:shulker", "clover:chattime", "clover:infinitechat", "clover:autogg",
				"clover:lyrics", "clover:breakreminder", "clover:togglesneak", "clover:snippets", "clover:timer",
				"locked:replay", "clover:chatstyle", "clover:chatfilter", "clover:compactchat", "clover:horsestats");

		markNew("clover:bossbar", "clover:hits", "clover:handpos", "clover:snippets", "clover:timer", "clover:performance",
				"clover:waypoints", "clover:minimap", "clover:fog", "clover:lowoverlays", "clover:weatherchanger",
				"clover:particles", "clover:togglesneak", "clover:togglestatus", "clover:chatfilter", "clover:compactchat",
				"clover:crosshair", "clover:fullbright", "clover:oldanimations");
	}

	public static void markNew(String... ids) {
		NEW.addAll(java.util.List.of(ids));
	}

	public static boolean isNew(GuiModule m) {
		return NEW.contains(m.id());
	}

	public static String of(GuiModule m) {
		return MAP.getOrDefault(m.id(), UTILITY);
	}
}
