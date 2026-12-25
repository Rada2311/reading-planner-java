package planner;

public class ReadingPlanner {
    static int pagesPerDay(int total, int read, int days) {
        if (total <= 0) {
            throw new IllegalArgumentException("Число страниц в книге должно быть положительным.");
        }
        if (read < 0 || read > total) {
            throw new IllegalArgumentException("Укажите число прочитанных страниц от 0 до " + total + ".");
        }
        if (days <= 0) {
            throw new IllegalArgumentException("Число дней должно быть положительным.");
        }

        int remaining = total - read;
        // Если остались лишние страницы, добавляем одну к дневной норме.
        return remaining / days + (remaining % days == 0 ? 0 : 1);
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Укажите по порядку общее число страниц, сколько прочитано и сколько дней осталось.");
            System.exit(1);
        }
        try {
            int total = Integer.parseInt(args[0]);
            int read = Integer.parseInt(args[1]);
            int days = Integer.parseInt(args[2]);
            int daily = pagesPerDay(total, read, days);
            System.out.println("Осталось страниц: " + (total - read));
            System.out.println("Страниц в день: " + daily);
        } catch (NumberFormatException e) {
            System.err.println("Введите целые числа в диапазоне от 0 до " + Integer.MAX_VALUE + ".");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
