package org.example;


import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import org.example.Console.Console;
import org.example.Utils.AppPaths;
import org.example.Utils.Logger;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {

    public static final String CONFIG_FILE_NAME = "config.json";

    public static final Console CONSOLE = new Console();
    public static final Logger LOGGER = new Logger(true);
    public static final AppPaths PATHS = new AppPaths();

    public static boolean GUI_ENABLED = true;  //True by default false if the parameter -nogui is provided
    public static boolean NEW_CONFIGURATION = false;  //Resets the application
    public static boolean SAVE_PASSWORDS = false;

    public static volatile boolean running = true;

    public static void main( String[] args ) {
        parseParams(args);
        if (GUI_ENABLED) {LOGGER.log("Gui not implemented \"-nogui\" option to silence ", Logger.LogSeverity.WARN);}

        CONSOLE.setScanState(true);

        LOGGER.log("Test error", Logger.LogSeverity.ERROR);
        LOGGER.log("Test warning", Logger.LogSeverity.WARN);
        LOGGER.log("Test message");

        while (running) {
            Thread.onSpinWait();
        }
    }

    private static void parseParams(String[] args) {
        for (String arg : args){
            if  (!arg.contains("-")) {throw new IllegalArgumentException("Invalid argument(s)");}

            switch (arg) {
                case "-nogui":
                    GUI_ENABLED = false;
                case "-newconfig":
                    NEW_CONFIGURATION = true;
                case "-save_passwords":
                    SAVE_PASSWORDS = true;
            }
        }
    }

    public static void stopApp() {
        running = false;
        CONSOLE.setScanState(false);
    }
}

