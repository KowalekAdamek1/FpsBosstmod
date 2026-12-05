package pl.fpsmax;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("fpsmax.properties");
    private static final Properties P = new Properties();
    static {
        if (Files.exists(FILE)) {
            try (InputStream in = Files.newInputStream(FILE)) { P.load(in); } catch (IOException ignored) { }
        }
    }
    public static boolean on(String key) { return "true".equals(P.getProperty(key)); }
    public static void set(String key, boolean v) { P.setProperty(key, Boolean.toString(v)); }
    public static void clear() { P.clear(); }
    public static void save() {
        try (OutputStream out = Files.newOutputStream(FILE)) { P.store(out, "FPS Max"); } catch (IOException ignored) { }
    }
    /** "minecraft:smoke" -> "smoke" */
    public static String path(Object id) {
        String s = String.valueOf(id);
        return s.substring(s.indexOf(':') + 1);
    }
}
