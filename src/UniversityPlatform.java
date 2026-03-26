import java.util.ArrayList;
import java.util.Scanner;

interface Enrollable{
    void enrollCourse(String course,String courseName);

    void enrollCourse(Course course);

    void enrollCourse(String courseName);
}
class University {
    private String universityName;
    private ArrayList<Faculty> faculties;

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public University(String universityName) {
        this.universityName = universityName;
        this.faculties = new ArrayList<>();
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public void displayFaculties() {
        System.out.println("Faculties in " + ":");
        for (Faculty f : faculties) {
            System.out.println(f);
        }
    }
}
class Faculty {
    private String facultyName;
    private  ArrayList<Department> departments;

    public Faculty(String facultyName) {
        this.facultyName = facultyName;
        this.departments = new ArrayList<>();
    }


    public String getFacultyName() {
        return facultyName;
    }
    public void setFacultyName(String facultyName){
        this.facultyName = facultyName;
    }
    public void addDepartment(Department department){
        departments.add(department);
    }
    public void displayDepartments(){
        System.out.println("Departments in" + facultyName + ":");
        for(Department d : departments){
            System.out.println(d);
        }
    }

}
class Department{
    private String departmentName;
    public String getDepartmentName(){
        return  departmentName;
    }
    public void setDepartmentName(String departmentName){
        this.departmentName = departmentName;
    }
    private ArrayList<Course> courses;
    public Department(String departmentName){
        this.departmentName = departmentName;
        this.courses = new ArrayList<>();
    }
    public void addCourse(Course course){
        courses.add(course);
    }
    public void displayCourses(){
        System.out.println("Courses in" + departmentName + ":");
        for(Course c : courses){
            System.out.println(c);
        }
    }
}
class Course{
    private String courseName;
    private String courseCode;
    private ArrayList<Assignment> assignments;
    public String getCourseName(){
        return courseName;
    }
    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public void setCourseCode(String courseCode){
        this.courseCode = courseCode;
    }
    public Course(String courseName,String courseCode){
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.assignments = new ArrayList<>();
    }
    public void addAssignment(Assignment assignment){
        assignments.add(assignment);
    }
    public void displayAssignments(){
        System.out.println("Assignments in" + courseName + ":");
        for(Assignment a :assignments){
            System.out.println(a);
        }
    }
}
class Assignment{
    private String name;
    private String dueDate;
    public Assignment(String name,String dueDate){
        this.name = name;
        this.dueDate = dueDate;
    }
    public String getName(){
        return  name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getDueDate(){
        return dueDate;
    }
    public void setDueDate(String dueDate){
        this.dueDate = dueDate;
    }
}
class Admission{
    private University university;
    public Admission(University university){
    }
    public boolean admitStudent(Student student,String facultyName,ArrayList<String> courses,int points) {
        if(points>=60){
            System.out.println(student.getStudentName() + "admitted to" + facultyName);
            student.enrollCourses(courses);
            return true;
        }
        else{
            System.out.println("Admission denied.Requirements are not met");
            return false;
        }
    }
}
class Student implements Enrollable {
    private String studentName;
    private String id;
    private String email;
    private String phoneNo;
    private ArrayList<Course> enrolledCourses;

    public Student(String studentName, String id, String email, String phoneNo) {
        this.studentName = studentName;
        this.id = id;
        this.email = email;
        this.phoneNo = phoneNo;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    @Override
    public void enrollCourse(String course, String courseName) {

    }

    @Override
    public void enrollCourse(Course course) {
        enrolledCourses.add(course);
        System.out.println("Enrolled in" + course.getCourseName());
    }

    @Override
    public void enrollCourse(String courseName) {
        System.out.println("Enrolling in" + courseName);

    }

    public void enrollCourses(ArrayList<String> courseNames) {
        for (String name : courseNames) {
            enrollCourse(name);
        }
    }
    public void displayCourses(){
        System.out.println("Courses enrolled by" + studentName + ":");
        for(Course c : enrolledCourses){
            System.out.println(c.getCourseName());
        }
    }
    public void displayStudentDetails(){
        System.out.println("\nSTUDENT DETAILS");
        System.out.println("Name :"+getStudentName());
        System.out.println("Id :"+getId());
        System.out.println("Email :"+getEmail());
        System.out.println("Phone number :"+getPhoneNo());
    }
}
class Lecturer {
    private String lecName;
    private String lecId;
    private String lecEmail;
    private String lecPhoneNo;

    public Lecturer(String lecName, String lecId, String lecEmail, String lecPhoneNo) {
        this.lecName = lecName;
        this.lecId = lecId;
        this.lecEmail = lecEmail;
        this.lecPhoneNo = lecPhoneNo;
    }

    public String getLecName() {
        return lecName;
    }

    public void setLecName(String lecName) {
        this.lecName = lecName;
    }

    public String getLecId() {
        return lecId;
    }

    public void setLecId(String lecId) {
        this.lecId = lecId;
    }

    public String getLecEmail() {
        return lecEmail;
    }

    public void setLecEmail(String lecEmail) {
        this.lecEmail = lecEmail;
    }

    public String getLecPhoneNo() {
        return lecPhoneNo;
    }

    public void setLecPhoneNo(String lecPhoneNo) {
        this.lecPhoneNo = lecPhoneNo;
    }

    public void teachCourse(Course course) {
        System.out.println(lecName + "is teaching" + course.getCourseName());


    }
    public void printLecDetails(){
        System.out.println("\nLECTURER DETAILS");
        System.out.println("Name :"+ getLecName());
        System.out.println("Id :"+ getLecId());
        System.out.println("Email :"+ getLecEmail());
        System.out.println("Phone number :" +getLecPhoneNo());
    }
}
public class UniversityPlatform {
    static void main() {
        University uni = new University("Kisii University");
        Faculty sist = new Faculty("School of Information Science and Technology");
        Department computing = new Department("Computing Sciences");
        Course comp = new Course("Computer Science", "comp");
        Assignment assign1 = new Assignment("java", "Two weeks");
        Student student = new Student("Einstein", "10500", "isabokealbert699@gmail.com", "123456");
        Lecturer lecturer = new Lecturer("Dr.Einstein", "L500", "einstein@gmail.com", "234556");
        Admission admission = new Admission(uni);
        comp.addAssignment(assign1);
        computing.addCourse(comp);
        sist.addDepartment(computing);
        uni.addFaculty(sist);
        student.displayStudentDetails();
        lecturer.printLecDetails();


        // Admit student and enroll courses
        ArrayList<String> courses = new ArrayList<>();
        courses.add("Computer Science");
        courses.add("Math101");
        admission.admitStudent(student, "School of Information Science and Technology", courses, 69);

        // Lecturer teaches a course
        lecturer.teachCourse(comp);

        // Interactive menu
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nUniversity Platform");
            System.out.println("1. View University Structure");
            System.out.println("2. View Courses");
            System.out.println("3. View Assignments");
            System.out.println("4. Enroll Course");
            System.out.println("5. Submit Assignment");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1 -> uni.displayFaculties();
                case 2 -> computing.displayCourses();
                case 3 -> comp.displayAssignments();
                case 4 -> {
                    student.enrollCourse(comp); // original
                    student.enrollCourse("Math101"); // overloaded
                }
                case 5 -> System.out.println("Assignment submitted.");
                case 6 -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }
}