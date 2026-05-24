// Main.java
public class Main {
    public static void main(String[] args) {

        // 1. Create and configure the Lecturer object
        Lecturer lecturer = new Lecturer();
        lecturer.setLecturerName("Dr. Alan Turing");
        lecturer.setCourseTeaching("Advanced Algorithms");

        // 2. Create and configure the Course object
        Course course = new Course();
        course.setCourseName("Advanced Algorithms");
        course.setCourseCode("CS404");
        // Assign the lecturer object to the course
        course.setLecturer(lecturer);

        // 3. Create and configure the Student object
        Student student = new Student();
        student.setStudentName("Ada Lovelace");
        student.setDegreeName("Computer Science");
        student.setCourseFollowing(course.getCourseCode());

        // --- Output the details to verify ---
        System.out.println("--- University Course Registration System ---");
        System.out.println("\n[Student Details]");
        System.out.println("Name: " + student.getStudentName());
        System.out.println("Degree: " + student.getDegreeName());
        System.out.println("Following Course: " + student.getCourseFollowing());

        System.out.println("\n[Course Details]");
        System.out.println("Course Name: " + course.getCourseName());
        System.out.println("Course Code: " + course.getCourseCode());

        // Fetching the lecturer's name *through* the course object
        System.out.println("Lecturer: " + course.getLecturer().getLecturerName());
    }
}