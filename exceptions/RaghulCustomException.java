package exceptions;

import java.io.IOException;
import java.util.Map;

/** Custom, chained, throw/throws, and exceptions in overridden methods. */
public class RaghulCustomException {
    static class BookingException extends Exception {
        final int seatsLeft;
        BookingException(String message, int seatsLeft, Throwable cause) {
            super(message, cause);
            this.seatsLeft = seatsLeft;
        }
    }

    private static int seats = 3;

    static void book(int wanted) throws BookingException {
        if (wanted > seats) throw new BookingException("Asked for " + wanted, seats, null);
        seats -= wanted;
        System.out.println("Booked " + wanted);
    }

    static void bookFrom(Map<String, String> form) throws BookingException {
        try {
            book(Integer.parseInt(form.get("seats")));
        } catch (NumberFormatException e) {
            throw new BookingException("Bad form", seats, e); // keeps the original cause
        }
    }

    static class Source { String read() throws IOException { return "source"; } }
    static class MemorySource extends Source {
        @Override String read() { return "memory"; } // an override may throw less, never more
    }

    public static void main(String[] args) {
        for (String value : new String[]{"2", "5", "two"}) {
            try {
                bookFrom(Map.of("seats", value));
            } catch (BookingException e) {
                System.out.println(e.getMessage() + ", " + e.seatsLeft + " left, cause: " + e.getCause());
            }
        }
        System.out.println(new MemorySource().read());
    }
}
