package org.example.Console.Commands;

import org.example.App;
import org.example.Console.CommandTemplate;

public class HelpCommand implements CommandTemplate {
    @Override
    public void run(String[] args) {

        if (args.length <= 1) {
            App.CONSOLE.reader.printAbove("No port provided");
        }



    }

    @Override
    public String getHelpMessage() {
        return "";
    }
}
