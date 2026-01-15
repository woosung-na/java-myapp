package annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Field Injection Annotation 정의
 * - @Target: 필드에만 적용
 * - @Retention: 런타임까지 유지
 * 
 * 사용 예: @Inject private OrderService orderService;
 */

@Target(ElementType.TYPE) // 클래스, 인터페이스, enum
@Retention(RetentionPolicy.RUNTIME)
public @interface MyComponent {
    String value() default ""; // 이름 속성
}