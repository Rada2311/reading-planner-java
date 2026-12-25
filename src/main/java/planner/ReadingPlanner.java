package planner;

public class ReadingPlanner {
    static int pagesPerDay(int total, int read, int days) {
        if (total <= 0) {
            throw new IllegalArgumentException("В книге должна быть хотя бы одна страница.");
        }
        if (read < 0 || read > total) {
            throw new IllegalArgumentException("Укажите число прочитанных страниц от 0 до " + total + ".");
        }
        if (days <= 0) {
            throw new IllegalArgumentException("Число дней должно быть положительным.");
        }

        int remaining = total - read;
        int dailyPages = remaining / days;
        if (remaining % days != 0) {
            dailyPages++;
        }
        return dailyPages;
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Укажите три числа: всего страниц, прочитано, осталось дней.");
            System.exit(1);
        }

        try {
            int total = Integer.parseInt(args[0]);
            int read = Integer.parseInt(args[1]);
            int days = Integer.parseInt(args[2]);
            int dailyPages = pagesPerDay(total, read, days);

            System.out.println("Осталось страниц: " + (total - read));
            System.out.println("Страниц в день: " + dailyPages);
        } catch (NumberFormatException e) {
            System.err.println("Введите три целых числа.");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
