public class LogLevels {
    
    public static String message(String logLine) {
        String MESSAGE = "";
        boolean add = false;

        for (int i = 0; i < logLine.length(); i++) {
            if (add) MESSAGE += logLine.charAt(i);
            
            if (logLine.charAt(i) == ':')
                add = true;
        }

        return MESSAGE.trim();
    }

    public static String logLevel(String logLine) {
        String log = "";

        for (int i = 0; i < logLine.length(); i++) {
            char c = logLine.charAt(i);
            
            if (c == '[')
                continue;
            if (c == ']')
                break;
            log += c;
        }

        return log.toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine) + " (" + logLevel(logLine) + ")";
    }
}
