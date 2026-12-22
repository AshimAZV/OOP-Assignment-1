public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        setName(name);
        setBagSize(bagSize);
    }

    private void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("a student name cannot be empty");
        }
        this.name = name.trim();
    }

    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a bag must be 1-100 l");
        }
        this.bagSize = size;
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }
}
