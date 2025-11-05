package com.example.patterns.behavioral.command.commands;

import com.example.patterns.behavioral.command.Command;
import com.example.patterns.behavioral.command.Light;

public class LightOnCommand implements Command {
    private final Light light;
    public LightOnCommand(Light light) { this.light = light; }
    @Override
    public void execute() { light.on(); }
}


