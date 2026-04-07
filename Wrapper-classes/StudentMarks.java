import java.util.ArrayList;

public class StudentMarks {
    public static void main(String[] args) {

        Object[] inputs = {"85", 95, Integer.valueOf(88), "null", "abc"};

        ArrayList<Integer> list = new ArrayList<>();

        for (Object obj : inputs) {
            try {
                if (obj instanceof String) {
                    String s = (String) obj;
                    if (!s.equals("null")) {
                        list.add(Integer.parseInt(s));
                    }
                } else if (obj instanceof Integer) {
                    list.add((Integer) obj);
                }
            } catch (Exception e) {
            }
        }

        int sum = 0;

        for (Integer val : list) {
            sum += val;
        }

        double avg = (double) sum / list.size();

        System.out.println("Average = " + avg);
    }
}