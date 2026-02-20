class Person {
    private String name;
    void setName(String name) {
        this.name = name;
    }
    String getName() {
        return name;
    }
}

class Student extends Person {
}

public class Main7 {
    public static void main(String[] args) {
        Student st = new Student();
        st.setName("Sumit");
        System.out.println(st.getName());
    }
}