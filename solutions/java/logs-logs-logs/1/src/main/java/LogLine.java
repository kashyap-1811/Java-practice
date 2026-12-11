public class LogLine {
    String logLine;
    
    public LogLine(String logLine) {
        this.logLine = logLine;
    }

    public LogLevel getLogLevel() {
        int startIdx = logLine.indexOf("[") + 1;
        int lastIdx = logLine.indexOf("]");

        String logString = logLine.substring(startIdx, lastIdx);

        switch(logString) {
            case "TRC": return LogLevel.TRACE;
            case "DBG": return LogLevel.DEBUG;
            case "INF": return LogLevel.INFO;
            case "WRN": return LogLevel.WARNING;
            case "ERR": return LogLevel.ERROR;
            case "FTL": return LogLevel.FATAL;
            default: return LogLevel.UNKNOWN;
        }
    }

    public String getOutputForShortLog() {
        LogLevel log = getLogLevel();
        
        int msgStart = logLine.indexOf(":") + 1;
        return String.valueOf(log.getCode()) + ":" + logLine.substring(msgStart).trim();
    }
}
