public class LambdaExample {
    public static void main(String[] args) {
        // 그냥 메서드 호출 (람다나 익명 클래스 전혀 사용 안함)
        // Runnable 로 익명할
        Runnable task = () -> System.out.println("Hello from runTask");
        runTask(task);
    }

    // 실제 동작하는 메서드
    public static void runTask(Runnable task) {
        task.run();
    }
}
