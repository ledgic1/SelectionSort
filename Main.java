import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(12, "Kelvin", 78.9));
        list.add(new Student(3, "Samantha", 91.2));
        list.add(new Student(21, "Diego", 84.5));
        list.add(new Student(8, "Riley", 62.3));
        list.add(new Student(17, "Aaliyah", 95.6));
        list.add(new Student(1, "Marcus", 88.0));
        list.add(new Student(4, "Jin", 72.4));
        list.add(new Student(15, "Priya", 90.1));
        list.add(new Student(6, "Omar", 69.9));
        list.add(new Student(10, "Luna", 99.0));

        System.out.println("Original List:");
        for (Student s : list) {
            System.out.println(s);
        }

        System.out.println("\nSorted by Grade:");
        SelectionSort.selectionSort(list, new StudentComparators.SortByGrade());
        for (Student s : list) {
            System.out.println(s);
        }

        System.out.println("\nSorted by Name:");
        SelectionSort.selectionSort(list, new StudentComparators.SortByName());
        for (Student s : list) {
            System.out.println(s);
        }

        System.out.println("\nSorted by Roll Number:");
        SelectionSort.selectionSort(list, new StudentComparators.SortByRollno());
        for (Student s : list) {
            System.out.println(s);
        }
    }
}