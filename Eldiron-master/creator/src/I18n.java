package eldiron;

public class I18n {
    public static class Language {
        public String id;
        public String label;
        public Language(String id, String label) {
            this.id = id;
            this.label = label;
        }
    }

    public static Language[] LANGUAGES = {
        // new Language("ar", "العربية (Arabic)"),
        // new Language("de", "Deutsch (German)"),
        // ...add other languages as needed
    };

    // Stub for language loader
    public static Object LANGUAGE_LOADER = null;
}
