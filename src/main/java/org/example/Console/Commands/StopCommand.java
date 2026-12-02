package org.example.Console.Commands;

import org.example.App;
import org.example.Console.CommandTemplate;
import org.example.Utils.Logger;

public class StopCommand implements CommandTemplate {
    @Override
    public void run(String[] args) {
        App.LOGGER.log("Stopping app", Logger.LogSeverity.LOG);
        App.stopApp();
    }

    @Override
    public String getHelpMessage() {
        return "";
    }
}
