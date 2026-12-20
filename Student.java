class Student extends Person {
    private int marks;

    public Student(String name, int age, int marks) {
        super(name, age);
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public void displayRole() {
        System.out.println("I am a Student");
    }

    public void displayResult() {
        if (marks >= 35) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}
