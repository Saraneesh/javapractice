public class Q1_UniversityStudentRegistration {
    static int totalStudents = 0;

    int studentId;
    String name;

    Q1_UniversityStudentRegistration(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId + ", Name: " + name);
    }

    static void displayTotalStudents() {
        System.out.println("Total registered students: " + totalStudents);
    }

    public static void main(String[] args) {
        Q1_UniversityStudentRegistration s1 = new Q1_UniversityStudentRegistration(101, "Arun");
        Q1_UniversityStudentRegistration s2 = new Q1_UniversityStudentRegistration(102, "Bala");
        Q1_UniversityStudentRegistration s3 = new Q1_UniversityStudentRegistration(103, "Cathy");
        Q1_UniversityStudentRegistration s4 = new Q1_UniversityStudentRegistration(104, "Divya");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        displayTotalStudents();
    }
}
