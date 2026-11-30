//Part 3
public class Course {

    // INSTANCE VARIABLES

    private String teacher;
    private String className;
    private int credits;
    private boolean majorRequirement;

    public Course(String teacher, String className, int credits, boolean majorRequirement) {
        this.setTeacher(teacher);
        this.setClassName(className);
        this.setCredits(credits);
        this.setMajorRequirement(majorRequirement);
    }

    public Course() {
        this("John Doe", "ENGL 101", 3, false);
    }
    
    //Hacker Challenge
    public Course(Course original) {
        if (original == null) {
            System.out.println("ERROR: trying to copy null object");
            System.exit(0);
        } else {
            this.setClassName(original.className);
            this.setCredits(original.credits);
            this.setMajorRequirement(original.majorRequirement);
            this.setTeacher(original.teacher);
        }

    }

    // MUTATORS

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void setMajorRequirement(boolean majorRequirement) {
        this.majorRequirement = majorRequirement;
    }

    // GETTERS

    public String getTeacher() {
        return teacher;
    }

    public String getClassName() {
        return className;
    }

    public int getCredits() {
        return credits;
    }

    public boolean getMajorRequirement() {
        return majorRequirement;
    }

    public boolean equals(Course other) {

        if (other == null) {
            return false;
        }

        return this.teacher.equals(other.teacher) && this.className.equals(other.className)
                && this.credits == other.credits && this.majorRequirement == other.majorRequirement;
    }

    // To String

    @Override
    public String toString() {
        return "Course{" +
                "teacher='" + teacher + '\'' +
                ", className='" + className + '\'' +
                ", credits=" + credits +
                ", majorRequirement=" + majorRequirement +
                '}';
    }

}
