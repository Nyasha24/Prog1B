package studentgrades;

import java.util.Arrays;

public class Student extends Person { // class represents a single student in the system 
    private int[] marks;
    private int markCount;

    public Student(String name, int maxSubjects) {
        super(name);
        this.marks = new int[maxSubjects];
        this.markCount = 0;
    }

    public void addMark(int mark) {
        if (markCount < marks.length) {
            marks[markCount++] = mark;
        } else {
            System.out.println("Cannot add more marks for " + getName());
        }
    }

    public double calculateAverage() {
        if (markCount == 0) return 0.0;
        int sum = 0;
        for (int i = 0; i < markCount; i++) {
            sum += marks[i];
        }
        return (double) sum / markCount;
    }

    public int getHighestMark() {
        if (markCount == 0) return 0;
        int max = marks[0];
        for (int i = 1; i < markCount; i++) {
            if (marks[i] > max) max = marks[i];
        }
        return max;
    }

    public int getLowestMark() {
        if (markCount == 0) return 0;
        int min = marks[0];
        for (int i = 1; i < markCount; i++) {
            if (marks[i] < min) min = marks[i];
        }
        return min;
    }

    @Override
    public String toString() { // method assisted by Open AI ChatGpt
        return getName() + " | Marks: " + Arrays.toString(Arrays.copyOf(marks, markCount))
                + " | Average: " + String.format("%.2f", calculateAverage());
    }
}