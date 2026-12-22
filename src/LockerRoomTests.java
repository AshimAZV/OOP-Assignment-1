
public class LockerRoomTests {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        test("locker size validation", () -> {
            check(new Locker(1, 1).getSize() == 1);
            expectError(() -> new Locker(1, 0),
                    "a locker size must be 1-100");
        });

        test("student and bag validation", () -> {
            expectError(() -> new Student("Aliya", 101),
                    "a bag must be 1-100 l");
            expectError(() -> new Student("   ", 10),
                    "a student name cannot be empty");
        });

        test("smallest suitable locker selection", () -> {
            LockerRoom room = sampleRoom();

            check(room.put(new Student("Aliya", 15)).getNumber() == 2);
            check(room.put(new Student("Dias", 25)).getNumber() == 4);
        });

        test("equal-size locker tie-breaking", () -> {
            LockerRoom room = sampleRoom();

            check(room.put(new Student("Erlan", 20)).getNumber() == 2);
        });

        test("allocation error handling", () -> {
            LockerRoom room = sampleRoom();

            room.put(new Student("Aliya", 15));

            expectError(() -> room.put(new Student("Aliya", 5)),
                    "Aliya already has a locker");

            expectError(() -> room.put(new Student("Timur", 90)),
                    "no free locker for Timur");
        });

        test("taking and finding lockers", () -> {
            LockerRoom room = sampleRoom();

            room.put(new Student("Aliya", 15));

            check(room.findLocker("Aliya").getNumber() == 2);
            check(room.take("Aliya").getName().equals("Aliya"));

            check(room.put(new Student("Bob", 10)).getNumber() == 1);

            expectError(() -> room.take("Unknown"),
                    "Unknown has no locker");
        });

        test("report volume calculations", () -> {
            LockerRoom room = sampleRoom();

            room.put(new Student("Aliya", 15));
            room.put(new Student("Dias", 25));
            room.put(new Student("Erlan", 18));

            String report = room.getReport();

            check(report.contains("Occupied lockers: 3 of 6"));
            check(report.contains("Free volume: 140 l"));
            check(report.contains(
                    "Occupied volume: 70 l (bags 58 l, empty 12 l)"
            ));
        });

        test("locker room capacity limit", () -> {
            LockerRoom room = new LockerRoom(1);

            room.addLocker(10);

            expectError(() -> room.addLocker(20),
                    "locker room is full");
        });

        System.out.println("\n-------------------------");
        System.out.println("Tests passed: " + passed + "/" + (passed + failed));
        System.out.println("Tests failed: " + failed);
        System.out.println("-------------------------");

        if (failed > 0) {
            System.exit(1);
        }
    }

    private static LockerRoom sampleRoom() {
        LockerRoom room = new LockerRoom(6);

        int[] sizes = {10, 20, 20, 30, 50, 80};

        for (int size : sizes) {
            room.addLocker(size);
        }

        return room;
    }

    private static void test(String description, Runnable action) {
        try {
            action.run();
            System.out.println("PASS - " + description);
            passed++;
        } catch (Throwable error) {
            System.out.println("FAIL - " + description
                    + " | " + error.getMessage());
            failed++;
        }
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("condition was false");
        }
    }

    private static void expectError(Runnable action,
                                    String expectedMessage) {
        try {
            action.run();
            throw new AssertionError(
                    "expected an error: " + expectedMessage
            );
        } catch (IllegalArgumentException | IllegalStateException ex) {
            check(ex.getMessage().equals(expectedMessage));
        }
    }
}
