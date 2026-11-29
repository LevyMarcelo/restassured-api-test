package br.com.restassured.config;

import io.github.cdimascio.dotenv.Dotenv;

public class Configuration {

    private static final Dotenv DOTENV = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    public static String getBaseUrl() {
        return getRequiredValue("BASE_URL");
    }

    public static String getBasePath() {
        return getRequiredValue("BASE_PATH");
    }

    private static String getRequiredValue(String key) {
        String value = System.getenv(key);

        if (value == null || value.isBlank()) {
            value = DOTENV.get(key);
        }

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Configuração obrigatória não encontrada: " + key
            );
        }

        return value.trim();
    }
}
