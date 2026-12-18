package utils;

import java.util.Locale;

public class TestDataResolver {

    public static String resolve(String value) {

        if (value == null || value.equals("BLANK")) {
            return "";
        }

        if (value.startsWith("UPPER(") && value.endsWith(")")) {
            return resolve(value.substring(6, value.length() - 1))
                    .toUpperCase(Locale.ROOT);
        }

        if (value.startsWith("SWAPCASE(") && value.endsWith(")")) {

            String original = resolve(
                    value.substring(9, value.length() - 1));

            StringBuilder result = new StringBuilder();

            for (char ch : original.toCharArray()) {
                if (Character.isUpperCase(ch)) {
                    result.append(Character.toLowerCase(ch));
                } else {
                    result.append(Character.toUpperCase(ch));
                }
            }

            return result.toString();
        }

        if (value.startsWith("DROP_LAST(") && value.endsWith(")")) {

            String original = resolve(
                    value.substring(10, value.length() - 1));

            return original.isEmpty() ? "" :
                    original.substring(0, original.length() - 1);
        }

        if (value.startsWith("REVERSE(") && value.endsWith(")")) {

            return new StringBuilder(
                    resolve(value.substring(8, value.length() - 1))
            ).reverse().toString();
        }

        if (value.startsWith("TYPO_DOMAIN(") && value.endsWith(")")) {

            String email = resolve(
                    value.substring(12, value.length() - 1));

            return email.replace("@", "@typo-");
        }

        return value
                .replace("{REGISTERED_EMAIL}",
                        ConfigReader.getProperty("registeredEmail"))
                .replace("{REGISTERED_PASSWORD}",
                        ConfigReader.getProperty("registeredPassword"))
                .replace("{UNREGISTERED_EMAIL}",
                        ConfigReader.getProperty("unregisteredEmail"))
                .replace("{SPACES}", "   ")
                .replace("{SPACE}", " ");
    }
}