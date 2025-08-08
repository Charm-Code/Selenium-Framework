package configutils

class ConfigReader {

    private static Properties properties = new Properties()

    static {

        try {
            def stream = ConfigReader.getClassLoader().getResourceAsStream("config.properties")
            properties.load(stream)

        }
        catch (NullPointerException e) {

            println "No config.properties file found : ${e.message}"

        }
        catch (Exception e) {
            println "Error loading config.properties file : ${e.message}"

        }

    }

    static String get(String key) {
        return properties.getProperty(key)
    }

    static boolean isHeadless() {
        return get("headless").toBoolean()
    }
}
