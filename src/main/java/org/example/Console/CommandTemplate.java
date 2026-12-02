package org.example.Console;

public interface CommandTemplate {

    public abstract void run(String[] args);
    public abstract String getHelpMessage();
}
