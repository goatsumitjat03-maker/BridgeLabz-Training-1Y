import java.util.ArrayList;
import java.util.Collections;

public class EmployeeData2 {
    public static void main(String[] args) {

        int[] ages = {25, 30, 19, 45, 22};

        ArrayList<Integer> list = new ArrayList<>();

        for (int age : ages) {
            list.add(age);
        }

        int youngest = Collections.min(list);
        int oldest = Collections.max(list);

        System.out.println("Youngest age = " + youngest);
        System.out.println("Oldest age = " + oldest);
    }
}