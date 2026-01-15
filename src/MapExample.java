import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        Map<Integer, String> fruits = new HashMap<>();

        // 1. 데이터 추가
        fruits.put(1, "Apple");
        fruits.put(2, "Banana");
        fruits.put(3, "Orange");
        fruits.put(4, "Banana");

        // 2. 전체:
        System.out.println("전체: " + fruits);

        // 3. key로 value 조회
        System.out.println("Key=1의 값: " + fruits.get(1));

        // 4. 포함 여부 확인
        System.out.println("Banana 포함? " + fruits.containsValue("Banana"));

        // 5. Orange 삭제
        fruits.remove(3);
        System.out.println("Orange 삭제 후: " + fruits);

        // 6. 크기 확인
        System.out.println("Map 크기: " + fruits.size());

        // 7. keySet 순회 // Key 집합 반환
        System.out.println("keySet 순회:");
        for (Integer key : fruits.keySet()) {
            System.out.println(key + " => " + fruits.get(key));
        }

        // 8. entrySet 순회 // 키 - 값 엔트리 집합 반환. 엔트리를 구분하는거
        System.out.println("entrySet 순회:");
        for (Map.Entry<Integer, String> entry : fruits.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }

}
