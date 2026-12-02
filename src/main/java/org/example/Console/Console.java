package org.example.Console;

import org.example.App;
import org.example.Utils.Logger;
import org.example.Console.Commands.*;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.util.HashMap;


public class Console {

    private boolean scanConsole;

    public final Terminal terminal;
    public final LineReader reader;

    public final HashMap<String,CommandTemplate> commands = new HashMap<>();

    public Console(){
        try {
            terminal = TerminalBuilder.builder().system(true).build();
            reader = LineReaderBuilder.builder().terminal(terminal).build();
        } catch (IOException e) {
            App.LOGGER.log("Couldn't build the console "+e, Logger.LogSeverity.ERROR);
            throw new RuntimeException(e);
        }

        commands.put("stop",new StopCommand());
        commands.put("setport", new SetPortCommand());
        commands.put("disconnect", new DisconnectCommand());
        commands.put("help", new HelpCommand());
        commands.put("status", new StatusCommand());
    }

    public void setScanState(boolean state) {
        if (state == scanConsole) {
            App.LOGGER.log("Tried to enable/disable console scanning twice", Logger.LogSeverity.WARN);
            return;
        }

        if (!state) {
            scanConsole = false;
            return;
        }

        scanConsole = true;

        Thread scanLoop = new Thread(this::startScanLoop);
        scanLoop.start();
    }

    private void startScanLoop() {
        while (scanConsole) {
            String input = reader.readLine(">");
            if (input.isBlank()) {continue;}

            String[] args = input.split(" ");
            if (args.length == 0) {continue;}

            CommandTemplate command = commands.get(args[0]);

            if (command == null) {
                App.LOGGER.log("Invalid command", Logger.LogSeverity.WARN);
                continue;
            }

            command.run(args);
        }
    }

    public boolean isScanning() {
        return scanConsole;
    }
}
