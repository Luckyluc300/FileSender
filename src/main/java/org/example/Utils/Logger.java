package org.example.Utils;

import org.example.App;
import org.example.Console.Console;

import java.nio.file.Path;
import java.time.ZonedDateTime;

public class Logger {

    public final Path LOG_FILE;

    public final boolean CONSOLE_LOGGING;
    public final boolean FILE_LOGGING;

    public Logger(boolean consoleLogging) {
        CONSOLE_LOGGING = consoleLogging;
        FILE_LOGGING = false;
        LOG_FILE = null;
    }

    public Logger(boolean consoleLogging, boolean fileLogging, Path logFile) {
        CONSOLE_LOGGING = consoleLogging;
        FILE_LOGGING = fileLogging;
        LOG_FILE = logFile;
    }

    public void log(String message) {
        String prefix = getMessagePrefix(LogSeverity.LOG);

        if (CONSOLE_LOGGING) {consoleLog(prefix, message, LogSeverity.LOG);}
        if (FILE_LOGGING) {fileLog(prefix, message, LogSeverity.LOG);}
    }

    public void log(String message, LogSeverity severity) {
        String prefix = getMessagePrefix(severity);

        if (CONSOLE_LOGGING) {consoleLog(prefix, message, severity);}
        if (FILE_LOGGING) {fileLog(prefix, message, severity);}
    }

    private void consoleLog(String prefix, String message, LogSeverity severity) {
        App.CONSOLE.reader.printAbove(prefix + severity.getColor() + message + RESET_COLOR);
    }

    private void fileLog(String prefix, String message, LogSeverity severity) {
    }

    private String getMessagePrefix(LogSeverity severity) {
        String messagePrefix = "";

        ZonedDateTime dateTime = ZonedDateTime.now();

        messagePrefix += "[" + dateTime.getYear() + "/" + dateTime.getMonthValue() + "/" + dateTime.getDayOfMonth() + "]"; //Adds the date "year/month/day"
        messagePrefix += "[" + dateTime.getHour() + ":" + dateTime.getMinute() + ":" + dateTime.getSecond() + "]"; //Adds the time "hour:minute:second"

        messagePrefix += "[" + severity.name() + "]"; //Adds the severity
        messagePrefix += ": ";  //Add a ":" to signal the start of the message
        //Total render " [2026/12/2] [11:47:36] [WARN] "

        return messagePrefix;
    }

    private final String RESET_COLOR = "\u001B[0m";

    public enum LogSeverity {
        LOG,
        WARN,
        ERROR;

        public String getColor() {
            switch (this) {
                case WARN -> {
                    return "\u001B[33m";
                }
                case ERROR -> {
                    return "\u001B[31m";
                }
                default -> {
                    return "";
                }
            }
        }
    }
}
