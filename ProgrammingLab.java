public class ProgrammingLab extends LabCourse {
    protected String language;
    protected int numberOfPCs;
    public ProgrammingLab(String courseCode, String courseTitle, int labNumber, String labInstructor,
                          String language, int numberOfPCs) {
        super(courseCode, courseTitle, labNumber, labInstructor);
        this.language = language;
        this.numberOfPCs = numberOfPCs;
        System.out.println("ProgrammingLab Constructor Called");
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Programming Language: " + language);
        System.out.println("Number of PCs: " + numberOfPCs);
    }
    public void conductLab() {
        System.out.println("Conducting Programming Lab in " + language);
    }
    @Override
    public String toString() {
        return super.toString() + ", ProgrammingLab [Language=" + language + ", PCs=" + numberOfPCs + "]";
    }
}
