public class Student {
    private int rollno;
    private String name;
    private double grade;

    public Student(int rollno, String name, double grade) {
        this.rollno = rollno;
        this.name = name;
        this.grade = grade;
    }

    public int getRollno() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    public String toString() {
        return rollno + " - " + name + " - Grade: " + grade;
    }
}
