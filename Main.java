public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Nagurbi", 19, 85);
        Student s2 = new Student("Bhavya", 19, 30);

        Student[] students = {s1, s2};

        for (Student s : students) {
            System.out.println("Name: " + s.getName());
            System.out.println("Age: " + s.getAge());
            System.out.println("Marks: " + s.getMarks());

            s.displayRole();
            s.displayResult();

            System.out.println("----------------");
        }
    }
}
