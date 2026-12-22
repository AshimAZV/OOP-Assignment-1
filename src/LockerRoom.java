public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("locker room capacity must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalStateException("locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (findLockerOrNull(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker candidate = lockers[i];
            if (candidate.isFree() && candidate.getSize() >= student.getBagSize()) {
                if (best == null
                        || candidate.getSize() < best.getSize()
                        || (candidate.getSize() == best.getSize()
                            && candidate.getNumber() < best.getNumber())) {
                    best = candidate;
                }
            }
        }

        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Student take(String name) {
        Locker locker = findLockerOrNull(name);
        if (locker == null) {
            throw new IllegalStateException(normalizeName(name) + " has no locker");
        }
        return locker.take();
    }

    public Locker findLocker(String name) {
        Locker locker = findLockerOrNull(name);
        if (locker == null) {
            throw new IllegalStateException(normalizeName(name) + " has no locker");
        }
        return locker;
    }

    private Locker findLockerOrNull(String name) {
        String normalized = normalizeName(name);
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equalsIgnoreCase(normalized)) {
                return lockers[i];
            }
        }
        return null;
    }

    private String normalizeName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("a student name cannot be empty");
        }
        return name.trim();
    }

    public int getCount() {
        return count;
    }

    public Locker[] getLockers() {
        Locker[] copy = new Locker[count];
        for (int i = 0; i < count; i++) {
            copy[i] = lockers[i];
        }
        return copy;
    }

    public String getStatus() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                result.append(System.lineSeparator());
            }
            result.append(formatLocker(lockers[i], false));
        }
        return result.toString();
    }

    public String getReport() {
        StringBuilder result = new StringBuilder();
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (i > 0) {
                result.append(System.lineSeparator());
            }
            result.append(formatLocker(locker, true));

            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                occupiedCount++;
                occupiedVolume += locker.getSize();
                bagVolume += locker.getOwner().getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
        }

        result.append(System.lineSeparator())
              .append("Occupied lockers: ").append(occupiedCount)
              .append(" of ").append(count)
              .append(System.lineSeparator())
              .append("Free volume: ").append(freeVolume).append(" l")
              .append(System.lineSeparator())
              .append("Occupied volume: ").append(occupiedVolume)
              .append(" l (bags ").append(bagVolume)
              .append(" l, empty ").append(emptyVolume).append(" l)");
        return result.toString();
    }

    private String formatLocker(Locker locker, boolean includeEmptySpace) {
        StringBuilder line = new StringBuilder();
        line.append("Locker ").append(locker.getNumber())
            .append(" (").append(locker.getSize()).append(" l): ");

        if (locker.isFree()) {
            line.append("free");
        } else {
            Student owner = locker.getOwner();
            line.append(owner.getName())
                .append(", bag ").append(owner.getBagSize()).append(" l");
            if (includeEmptySpace) {
                line.append(", empty ").append(locker.getEmptySpace()).append(" l");
            }
        }
        return line.toString();
    }
}
