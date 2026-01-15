abstract class Animal {
    String name;

    public Animal(String name) {
        this.name = name;
    }

    // 추상 메서드 (하위 클래스에서 반드시 구현해야 함)
    abstract void makeSound();

    public void sleep() {
        System.out.println(name + " is sleeping...");
    }
}

// 구체적인 동물 클래스 (Cat)
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(name + " says: Meow~");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(name + " says: Woof!");
    }
}

public class AbstractMain {
    public static void main(String[] args) {
        Animal dog = new Dog("Buddy");
        Animal cat = new Cat("Kitty");

        dog.makeSound(); // 강아지 울음소리
        cat.makeSound(); // 고양이 울음소리

        dog.sleep(); // 강아지 잠
        cat.sleep(); // 고양이 잠
    }
}