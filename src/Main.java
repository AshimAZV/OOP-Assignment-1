import java.util.Scanner;

public class Main {
    private static final int[] DEFAULT_LOCKER_SIZES = {10, 20, 20, 30, 50, 80};

    public static void main(String[] args) {
        LockerRoom room = createDefaultRoom();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Gym Locker Room. Type help for commands.");
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] words = line.split("\\s+");
            String command = words[0].toLowerCase();
            try {
                switch (command) {
                    case "put":
                        requireWordCount(words, 3, "put <name> <bag-size>");
                        int bagSize = parseInteger(words[2], "bag size");
                        Student student = new Student(words[1], bagSize);
                        Locker assigned = room.put(student);
                        System.out.println(student.getName() + " -> locker "
                                + assigned.getNumber() + " (" + assigned.getSize() + " l)");
                        break;
                    case "take":
                        requireWordCount(words, 2, "take <name>");
                        Locker occupiedLocker = room.findLocker(words[1]);
                        Student returned = room.take(words[1]);
                        System.out.println(returned.getName() + " took the bag from locker "
                                + occupiedLocker.getNumber());
                        break;
                    case "where":
                        requireWordCount(words, 2, "where <name>");
                        Locker found = room.findLocker(words[1]);
                        System.out.println(words[1] + ": locker " + found.getNumber());
                        break;
                    case "status":
                        requireWordCount(words, 1, "status");
                        System.out.println(room.getStatus());
                        break;
                    case "report":
                        requireWordCount(words, 1, "report");
                        System.out.println(room.getReport());
                        break;
                    case "day":
                        requireWordCount(words, 2, "day <six-digit-barcode>");
                        runTask4(words[1]);
                        break;
                    case "help":
                        printHelp();
                        break;
                    case "exit":
                        requireWordCount(words, 1, "exit");
                        return;
                    default:
                        throw new IllegalArgumentException("unknown command '" + words[0] + "'");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Error: bag size must be an integer");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static LockerRoom createDefaultRoom() {
        LockerRoom room = new LockerRoom(DEFAULT_LOCKER_SIZES.length);
        for (int size : DEFAULT_LOCKER_SIZES) {
            room.addLocker(size);
        }
        return room;
    }

    private static void requireWordCount(String[] words, int expected, String usage) {
        if (words.length != expected) {
            throw new IllegalArgumentException("usage: " + usage);
        }
    }

    private static int parseInteger(String value, String description) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            throw new NumberFormatException(description + " is not an integer");
        }
    }

    private static void printHelp() {
        System.out.println("Commands:");
        System.out.println("  put <name> <bag-size>  - assign the smallest suitable free locker");
        System.out.println("  take <name>            - return a student's bag");
        System.out.println("  where <name>           - find the student's locker");
        System.out.println("  status                 - print all lockers");
        System.out.println("  report                 - print locker and volume statistics");
        System.out.println("  day <barcode>          - run Task 4 using a six-digit barcode");
        System.out.println("  exit                   - close the program");
    }

    private static void runTask4(String barcode) {
        if (barcode.length() != 6) {
            throw new IllegalArgumentException("barcode must contain exactly 6 digits");
        }
        for (int i = 0; i < barcode.length(); i++) {
            if (barcode.charAt(i) < '0' || barcode.charAt(i) > '9') {
                throw new IllegalArgumentException("barcode must contain exactly 6 digits");
            }
        }

        LockerRoom dayRoom = createDefaultRoom();
        System.out.println("Task 4 - barcode " + barcode);
        for (int i = 0; i < 6; i++) {
            int bagSize = (Character.digit(barcode.charAt(i), 10) + 1) * 5;
            task4Put(dayRoom, "S" + (i + 1), bagSize);
        }

        task4Take(dayRoom, "S2");
        task4Take(dayRoom, "S5");
        task4Put(dayRoom, "S7", 40);
        task4Put(dayRoom, "S8", 15);

        System.out.println("Final report:");
        System.out.println(dayRoom.getReport());
    }

    private static void task4Put(LockerRoom room, String name, int bagSize) {
        try {
            Locker locker = room.put(new Student(name, bagSize));
            System.out.println(name + " -> locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l)");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void task4Take(LockerRoom room, String name) {
        try {
            Locker locker = room.findLocker(name);
            Student returned = room.take(name);
            System.out.println(returned.getName() + " took the bag from locker " + locker.getNumber());
        } catch (IllegalArgumentException | IllegalStateException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
