package kinetic;

import kinetic.service.BodyFactory;
import kinetic.service.BodyRepository;
import kinetic.service.EnergyCalculator;
import kinetic.storage.BodyFileStorage;
import kinetic.ui.ConsoleInputReader;
import kinetic.ui.ConsoleMenu;
import kinetic.ui.ConsolePrinter;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        BodyFactory factory = new BodyFactory();
        ConsolePrinter printer = new ConsolePrinter(System.out);
        ConsoleInputReader reader = new ConsoleInputReader(new Scanner(System.in), printer);
        ConsoleMenu menu = new ConsoleMenu(new BodyRepository(), factory, new EnergyCalculator(),
                new BodyFileStorage(factory), reader, printer);
        menu.run();
    }
}
