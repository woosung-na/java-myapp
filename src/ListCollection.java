import java.util.ArrayList;
import java.util.List;

public class ListCollection {
    public static void main(String[] args) {
        // 1. 리스트 생성 (Arraylist)
        List<String> fruits = new ArrayList<>();

        // 2. Data 추가
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Banana");

        // 3. 전체: []
        System.out.println("전체: " + fruits);

        // 4. 첫 번째 요소: fruits(0)
        System.out.println("첫 번째 요소: " + fruits.get(0));

        // 5. Banana 포함? fruits.contains()
        System.out.println("Banana 포함? " + fruits.contains("Banana"));

        // 6. Orange 삭제 후:
        fruits.remove("Orange");
        System.out.println("Orange 삭제 후: " + fruits);

        // 7. 리스트 크기:
        System.out.println("리스트 크기: " + fruits.size());

        // 8. for-each 순회: String 기반
        System.out.println("for-each 순회: ");
        for (String fruit : fruits) {
            System.out.println(" - " + fruit);
        }

        // 9. 인덱스 기반 for문:
        System.out.println("인덱스 기반 for문: ");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println(i + "번째: " + fruits.get(i));
        }
    }
}
