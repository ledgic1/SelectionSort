import java.util.Comparator;

public class StudentComparators {

    // sort by roll number
    public static class SortByRollno implements Comparator<Student> {
        public int compare(Student s1, Student s2) {
            return Integer.compare(s1.getRollno(), s2.getRollno());
        }
    }

    // sort by name alphabetically
    public static class SortByName implements Comparator<Student> {
        public int compare(Student s1, Student s2) {
            return s1.getName().compareToIgnoreCase(s2.getName());
        }
    }

    // sort by grade lowest to highest
    public static class SortByGrade implements Comparator<Student> {
        public int compare(Student s1, Student s2) {
            return Double.compare(s1.getGrade(), s2.getGrade());
        }
    }
}