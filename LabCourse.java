public class LabCourse extends Course {
    protected int labNumber;
    protected String labInstructor;
    public LabCourse(String courseCode, String courseTitle, int labNumber, String labInstructor) {
        super(courseCode, courseTitle);
        this.labNumber = labNumber;
        this.labInstructor = labInstructor;
        System.out.println("LabCourse Constructor Called");
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Lab Number: " + labNumber);
        System.out.println("Lab Instructor: " + labInstructor);
    }
    @Override
    public String toString() {
        return super.toString() + ", LabCourse [LabNumber=" + labNumber + ", Instructor=" + labInstructor + "]";
    }
}
