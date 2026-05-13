import java.util.HashMap;
import java.util.Map;

class ConfigurationManager {
    private static ConfigurationManager instance;
    private Map<String, String> config = new HashMap<>();
    private ConfigurationManager() {
        System.out.println("Configuration initialized");
    }
    public static ConfigurationManager getInstance() {

        if (instance == null) {
            instance = new ConfigurationManager();
        }

        return instance;
    }

    public void setValue(String key, String value) {
        config.put(key, value);
    }

    public String getValue(String key) {
        return config.get(key);
    }

    public void persist() {
        System.out.println("Configuration saved");
    }
}

public class Main {

    public static void main(String[] args) {

        ConfigurationManager manager =
                ConfigurationManager.getInstance();

        manager.setValue("language", "ru");
        manager.setValue("theme", "dark");

        System.out.println(
                manager.getValue("language"));

        manager.persist();
    }
}
