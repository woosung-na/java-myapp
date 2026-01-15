import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        // 1. 리스트 생성 (Arraylist)
        Queue<String> fruits = new LinkedList<>();

        // 2. Data 추가
        fruits.offer("Apple");
        fruits.offer("Banana");
        fruits.offer("Orange");
        fruits.offer("Banana");

        // 3. forEqch 사용
        for (String item : fruits) {
            System.out.println(item);
        }

        // 4. poll() 사용 (FIFO 꺼내기)
        while (!fruits.isEmpty()) {
            System.out.println(fruits.poll());
        }

        // 5. Iterator 사용
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

}
