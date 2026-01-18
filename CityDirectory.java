import java.util.HashMap;
import java.util.Map;

public class CityDirectory {
    public static void main(String[] args) {
        Map<String, Integer> cities = new HashMap<>();
        cities.put("Tashkent", 3000000);
        System.out.println(cities.get("Tashkent"));
    }
}
