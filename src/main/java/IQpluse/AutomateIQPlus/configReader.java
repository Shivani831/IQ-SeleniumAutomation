package IQpluse.AutomateIQPlus;

import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class configReader {

    private static Properties prop;
    public static void loadProperties() {
        if (prop != null) return; 

        try {
            Path p = Path.of("src/main/resources/config.properties");
            if (!Files.exists(p)) {throw new RuntimeException("config.properties not found at: " + p.toAbsolutePath());}
            try (FileInputStream fis = new FileInputStream(p.toFile())) {
                prop = new Properties();
                prop.load(fis);
            }
            System.out.println("Loaded config.properties");
        } catch (Exception e) {throw new RuntimeException("Failed to load config.properties", e);}
    }

    public static String get(String key) {
        if (prop == null) loadProperties();
        return prop.getProperty(key);
    }

    public static int getInt(String key, int defaultValue) {
        String v = get(key);
        if (v == null) return defaultValue;
        try { return Integer.parseInt(v); } catch (NumberFormatException e) { return defaultValue; }
    }
}
