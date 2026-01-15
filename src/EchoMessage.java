import java.util.Scanner;

public class EchoMessage {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("이름을 입력하세요 ");
        String name = scanner.nextLine();
        System.out.println("안녕하세요, " + name + "님!");
        System.out.print("나이를 입력하세요 ");
        int age = scanner.nextInt();
        System.out.println("당신은 " + age + "살 입니다.");
        scanner.close();
        Thread.sleep(2000);
        System.out.println(name + "님은 " + age + "살입니다.");

    }
}
