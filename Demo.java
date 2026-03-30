public class Demo {
    public static void main(String[] args) {

        System.out.println("----- Course Object -----");
        Course c = new Course("CS101", "Intro to CS");
        c.startCourse();
        c.display();
        System.out.println(c.toString());
        c.endCourse();

        System.out.println("\n----- LabCourse Object -----");
        LabCourse lc = new LabCourse("CS102", "Data Structures", 1, "Dr. Ahmed");
        lc.startCourse();
        lc.display();
        System.out.println(lc.toString());
        lc.endCourse();

        System.out.println("\n---- ProgrammingLab Object ----");
        ProgrammingLab pl = new ProgrammingLab("CS103", "OOP", 2, "Sir Ali", "Java", 30);
        pl.startCourse();
        pl.display();
        pl.conductLab();
        System.out.println(pl.toString());
        pl.endCourse();
    }
}
