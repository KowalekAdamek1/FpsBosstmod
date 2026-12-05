package pl.fpsmax;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;

public final class Presets {
    public static void max() {
        Config.clear();
        for (String[] o : Lists.PARTICLES) if (!o[0].equals("p_half")) Config.set(o[0], true);
        for (String k : new String[]{"d_32", "e_item_frame", "e_glow_item_frame", "e_painting", "e_experience_orb", "e_bat",
                "w_weather", "w_clouds", "w_rain", "w_ambient", "a_tex", "a_bobhurt", "a_bob", "hud_vig"}) Config.set(k, true);
        video(4, 1, 0.5);
    }
    public static void balanced() {
        Config.clear();
        for (String k : new String[]{"p_half", "d_64", "p_rain", "p_large_smoke", "p_campfire_cosy_smoke", "w_weather", "w_rain"}) Config.set(k, true);
        video(8, 5, 0.75);
    }
    private static void video(int render, int sim, double entities) {
        Options o = Minecraft.getInstance().options;
        o.renderDistance().set(render);
        o.simulationDistance().set(sim);
        o.entityDistanceScaling().set(entities);
        o.framerateLimit().set(260);
        o.enableVsync().set(false);
        o.entityShadows().set(false);
        o.ambientOcclusion().set(false);
        o.biomeBlendRadius().set(0);
        o.mipmapLevels().set(0);
        o.bobView().set(false);
        o.screenEffectScale().set(0.0);
        o.fovEffectScale().set(0.0);
        o.darknessEffectScale().set(0.0);
        o.glintSpeed().set(0.0);
        o.menuBackgroundBlurriness().set(0);
        o.save();
        Config.save();
    }
}
