import java.util.LinkedHashMap;

public class Main {
    public static void main(String[] args) {

        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

        for (int num : tags) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : map.keySet()) {
            System.out.println(num + " -> " + map.get(num) + " player(s)");
        }
    }
}