package org.example.Utils;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import org.example.App;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Json {
    private static void parseJson() {
        Gson gson = new Gson();

        if (!Files.exists(App.PATHS.jsonFile)) {  //If configuration file does not exist
            try {
                Files.createFile(App.PATHS.jsonFile);
                Files.write(App.PATHS.jsonFile, "{}".getBytes());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


        }

        try {
            JsonData data = gson.fromJson(Files.readString(App.PATHS.jsonFile), JsonData.class);
        } catch (JsonSyntaxException | IOException e) {
            throw new RuntimeException(e);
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
}
