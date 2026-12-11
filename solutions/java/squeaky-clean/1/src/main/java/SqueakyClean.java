class SqueakyClean {
    static String clean(String identifier) {
        // Task 1: Replace spaces with underscores
        String replacedSpaces = identifier.replace(' ', '_');

        StringBuilder result = new StringBuilder();
        boolean doCapital = false;

        for (char c : replacedSpaces.toCharArray()) {
            // Task 2: Convert kebab-case to camelCase
            if (c == '-') {
                doCapital = true;
                continue;
            }
            if (doCapital) {
                c = Character.toUpperCase(c);
                doCapital = false;
            }

            // Task 3: Convert leetspeak to normal text
            c = switch (c) {
                case '4' -> 'a';
                case '3' -> 'e';
                case '0' -> 'o';
                case '1' -> 'l';
                case '7' -> 't';
                default -> c;
            };

            // Task 4: Omit characters that are not letters (keep underscores)
            if (Character.isLetter(c) || c == '_') {
                result.append(c);
            }
        }

        return result.toString();
    }
}
