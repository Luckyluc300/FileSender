package org.example;


import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {

    public static final String CONFIG_FILE_NAME = "config.json";

    public static boolean GUI_ENABLED = true;  //True by default false if the parameter -nogui is provided
    public static boolean NEW_CONFIGURATION = false;  //Resets the application
    public static boolean SAVE_PASSWORDS = false;

    public static void main( String[] args ) {
        parseParams(args);
        if (GUI_ENABLED) {System.out.println("Gui not implemented yet");}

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

    private static void parseJson() {
        Gson gson = new Gson();

        if (!Files.exists(Pathes.jsonFile)) {  //If configuration file does not exist
            try {
                Files.createFile(Pathes.jsonFile);
                Files.write(Pathes.jsonFile, "{}".getBytes());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


        }

        try {
            JsonData data = gson.fromJson(Files.readString(Pathes.jsonFile), JsonData.class);
        } catch (JsonSyntaxException e) {
            "e".hashCode();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public class Pathes {
        public static Path appFile;
        public static Path mainFolder;
        public static Path jsonFile;

        static {
            try {

                appFile = Path.of(App.class.getProtectionDomain().getCodeSource().getLocation().toURI());
                mainFolder = appFile.getParent();
                jsonFile = mainFolder.resolve(App.CONFIG_FILE_NAME);

            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class JsonData {
    public String deviceName;
    public String port;
    public String password;
    public List<Device> registeredDevices;
}

class Device {
    public String deviceName;
    public String devicePassword;
    public int devicePort;
    public String deviceAddress;
}