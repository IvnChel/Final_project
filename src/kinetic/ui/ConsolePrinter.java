package kinetic.ui;

import kinetic.model.Body;
import kinetic.model.BodyType;
import kinetic.model.EnergyReport;

import java.io.PrintStream;
import java.util.List;

public class ConsolePrinter {
    private final PrintStream out;

    public ConsolePrinter(PrintStream out) {
        this.out = out;
    }

    public void print(String text) {
        out.print(text);
    }

    public void println(String text) {
        out.println(text);
    }

    public void printError(String message) {
        out.println("Ошибка: " + message);
    }

    public void printMenu() {
        out.println();
        out.println("=== Кинетическая энергия тел ===");
        out.println("1. Добавить тело");
        out.println("2. Показать все тела");
        out.println("3. Найти тело по названию");
        out.println("4. Удалить тело");
        out.println("5. Суммарная и максимальная энергия");
        out.println("6. Рейтинг по энергии");
        out.println("7. Сохранить в файл");
        out.println("8. Загрузить из файла");
        out.println("0. Выход");
    }

    public void printTypes() {
        BodyType[] types = BodyType.values();
        for (int i = 0; i < types.length; i++) {
            out.printf("%d. %s%n", i + 1, types[i].getTitle());
        }
    }

    public void printBody(Body body) {
        out.printf("%s%n  Кинетическая энергия: %.2f Дж%n", body, body.kineticEnergy());
    }

    public void printBodies(List<Body> bodies) {
        if (bodies.isEmpty()) {
            out.println("Список пуст");
            return;
        }
        bodies.forEach(this::printBody);
    }

    public void printRanking(List<EnergyReport> reports) {
        if (reports.isEmpty()) {
            out.println("Список пуст");
            return;
        }
        int place = 1;
        for (EnergyReport report : reports) {
            out.printf("%d. %s (%s): %.2f Дж%n", place++, report.name(), report.type().getTitle(), report.energy());
        }
    }

    public void printTotals(double total, Body maxBody) {
        out.printf("Суммарная энергия: %.2f Дж%n", total);
        out.printf("Максимум: %s (%.2f Дж)%n", maxBody.getName(), maxBody.kineticEnergy());
    }
}
