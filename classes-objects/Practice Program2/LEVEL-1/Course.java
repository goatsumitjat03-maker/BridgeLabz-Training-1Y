class Course {
    String courseName;
    int duration;
    double fee;

    static String instituteName = "GLA University";

    Course(String c, int d, double f) {
        courseName = c;
        duration = d;
        fee = f;
    }

    void displayCourseDetails() {
        System.out.println(courseName + " " + duration +
                " months Fee: " + fee +
                " Institute: " + instituteName);
    }

    static void updateInstituteName(String name) {
        instituteName = name;
    }

    public static void main(String[] args) {
        Course c1 = new Course("Java", 6, 5000);
        Course c2 = new Course("Python", 4, 4000);

        c1.displayCourseDetails();

        Course.updateInstituteName("IIT Delhi");

        c2.displayCourseDetails();
    }
}