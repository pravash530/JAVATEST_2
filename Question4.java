class Student {

    String name;
    int marksObtained;

    static String collegeName = "LPU";
    static final int MAX_MARKS = 100;


    Student(String name, int marksObtained) {
        this.name = name;
        this.marksObtained = marksObtained;
    }

    public void printPercentage() {

        double percentage = ((double) marksObtained / MAX_MARKS) * 100;

        System.out.println("Name: " + name);
        System.out.println("College: " + collegeName);
        System.out.println("Marks Obtained: " + marksObtained);
        System.out.printf("Percentage: %.2f%%\n\n", percentage);
    }
}

public class Question4 {

    public static void main(String[] args) {

        Student s1 = new Student("pravash", 87);
        Student s2 = new Student("vinu", 92);

        s1.printPercentage();
        s2.printPercentage();

    }
}