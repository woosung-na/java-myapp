interface Animal {
    // String name; 인터페이스는 상태(필드)를 가질 수 없다.

    /*
     * public Animal(String name) {
     * this.name = name;
     * }
     */

    // 추상 메서드 (하위 클래스에서 반드시 구현해야 함)
    /* abstract void makeSound(); */
    void makeSound(); // 인터페이스는 추상 메서드만 가짐

    // 공통 기능은 default 메소드로 제공
    default void sleep(String name) {
        System.out.println(name + " is sleeping...");
    }
}

// 인터페이스 구현 동물 클래스 (Cat)
class Cat implements Animal {
    private String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow~");
    }

    // sleep 메서드 호출 위한 편의 메서드
    public void sleep() {
        Animal.super.sleep(this.name);
    }
}

class Dog implements Animal {
    private String name;

    public Dog(String name) {
        this.name = name;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }

    public void sleep() {
        Animal.super.sleep(this.name);
    }
}

public class InterfaceMain {
    public static void main(String[] args) {
        // 인터페이스 타입으로 다형성 적용
        Dog dog = new Dog("Buddy");
        Cat cat = new Cat("Kitty");

        dog.makeSound(); // 강아지 울음소리
        cat.makeSound(); // 고양이 울음소리

        dog.sleep(); // 강아지 잠
        cat.sleep(); // 고양이 잠
    }
}