package annotation;

public class Main {
    public static void main(String[] args) {
        // 1단계: OrderService 클래스 객체 가져오기
        Class<?> clazz = OrderService.class;
        // 2단계: @MyComponent Annotation 존재 여부 확인
        if (clazz.isAnnotationPresent(MyComponent.class)) {
            // 3단계: Annotation 객체 가져오기
            MyComponent annotation = clazz.getAnnotation(MyComponent.class);
            // 4단계: Annotation의 value() 메서드 호출
            String componentName = annotation.value();
            // 5단계: 결과 출력
            System.out.println("컴포넌트 이름: " + componentName);
            System.out.println("클래스: " + clazz.getName());
        } else {
            System.out.println("@MyComponent annotation이 없습니다");
        }
    }
}