package basics;

public class RaghulDecisions {
    static String busFare(int age, boolean student) {
        if (age < 5) return "free";
        else if (age >= 60 || student) return "half";
        return "full";
    }

    static int daysIn(int month, int year) {
        return switch (month) {
            case 4, 6, 9, 11 -> 30;
            case 2 -> (year % 4 == 0 && year % 100 != 0) || year % 400 == 0 ? 29 : 28;
            default -> {
                if (month < 1 || month > 12) throw new IllegalArgumentException("month " + month);
                yield 31;
            }
        };
    }

    public static void main(String[] args) {
        System.out.println("age 3: " + busFare(3, false));
        System.out.println("age 20, student: " + busFare(20, true));
        System.out.println("age 35: " + busFare(35, false));
        System.out.println("Feb 2028: " + daysIn(2, 2028) + " days, Feb 2100: " + daysIn(2, 2100));
    }
}
