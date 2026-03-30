public class Course {
    protected String courseCode;
    protected String courseTitle;
    public Course(String courseCode, String courseTitle) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        System.out.println("Course Constructor Called");
    }
    public void startCourse() {
        System.out.println("Course " + courseTitle + " has started.");
    }
    public void endCourse() {
        System.out.println("Course " + courseTitle + " has ended.");
    }
    public void display() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Title: " + courseTitle);
    }
    public String toString() {
        return "Course [Code=" + courseCode + ", Title=" + courseTitle + "]";
    }
}

