package com.example.patterns;

import com.example.patterns.creational.builder.Pizza;
import com.example.patterns.creational.builder.PizzaBuilder;
import com.example.patterns.creational.factory.Button;
import com.example.patterns.creational.factory.Dialog;
import com.example.patterns.creational.factory.WebDialog;
import com.example.patterns.creational.prototype.Shape;
import com.example.patterns.creational.prototype.Circle;
import com.example.patterns.creational.singleton.Configuration;
import com.example.patterns.structural.adapter.RoundHole;
import com.example.patterns.structural.adapter.RoundPeg;
import com.example.patterns.structural.adapter.SquarePeg;
import com.example.patterns.structural.adapter.SquarePegAdapter;
import com.example.patterns.structural.decorator.DataSource;
import com.example.patterns.structural.decorator.FileDataSource;
import com.example.patterns.structural.decorator.EncryptionDecorator;
import com.example.patterns.structural.facade.ReportFacade;
import com.example.patterns.behavioral.strategy.CompressionContext;
import com.example.patterns.behavioral.strategy.ZipCompression;
import com.example.patterns.behavioral.observer.EventManager;
import com.example.patterns.behavioral.command.Light;
import com.example.patterns.behavioral.command.RemoteControl;
import com.example.patterns.behavioral.command.commands.LightOnCommand;
import com.example.patterns.behavioral.template.CsvDataParser;

public class Application {
    public static void main(String[] args) {
        System.out.println("== Creational ==");
        // Singleton
        Configuration.get().set("env", "prod");
        System.out.println("Config env=" + Configuration.get().get("env"));

        // Factory Method
        Dialog dialog = new WebDialog();
        Button button = dialog.render();
        button.onClick();

        // Builder
        Pizza pizza = new PizzaBuilder().size("L").cheese(true).pepperoni(true).build();
        System.out.println("Built pizza: " + pizza);

        // Prototype
        Shape original = new Circle(3.0);
        Shape copy = original.clone();
        System.out.println("Prototype original area=" + original.area() + ", copy area=" + copy.area());

        System.out.println("\n== Structural ==");
        // Adapter
        RoundHole hole = new RoundHole(5);
        SquarePeg smallSq = new SquarePeg(5);
        SquarePegAdapter adapter = new SquarePegAdapter(smallSq);
        System.out.println("Adapter fits=" + hole.fits(adapter));

        // Decorator
        DataSource source = new EncryptionDecorator(new FileDataSource("/tmp/data.txt"));
        source.write("secret");
        System.out.println("Decorator read=" + source.read());

        // Facade
        ReportFacade reportFacade = new ReportFacade();
        System.out.println("Facade report=" + reportFacade.generateDailyReport());

        System.out.println("\n== Behavioral ==");
        // Strategy
        CompressionContext ctx = new CompressionContext(new ZipCompression());
        System.out.println("Strategy result=" + ctx.compress("file.bin"));

        // Observer
        EventManager events = new EventManager("orderCreated");
        events.subscribe("orderCreated", data -> System.out.println("Listener1: " + data));
        events.subscribe("orderCreated", data -> System.out.println("Listener2: " + data));
        events.notify("orderCreated", "Order #123");

        // Command
        Light light = new Light();
        RemoteControl remote = new RemoteControl();
        remote.setCommand(new LightOnCommand(light));
        remote.pressButton();

        // Template Method
        CsvDataParser parser = new CsvDataParser();
        System.out.println("Template parsed count=" + parser.parse("a,b\nc,d\n"));
    }
}


