package solid;

interface InputDevice {
    void type();
}

interface Display {
    void display();
}

class Keyboard implements InputDevice {
    @Override
    public void type() {
        System.out.println("키보드를 사용하여 입력");
    }
}

class Monitor implements Display {
    @Override
    public void display() {
        System.out.println("모니터에 화면을 출력");
    }
}

class Computer {
    private final InputDevice inputDevice;
    private final Display display;

    public Computer(InputDevice inputDevice, Display display) {
        this.inputDevice = inputDevice;
        this.display = display;
    }

    // 해야할 명령어 내리기
    public void operate() {
        inputDevice.type();
        display.display();
    }
}

public class DipGood {
    public static void main(String[] args) {
        // 조립(Composition Root)에서만 구현체를 선택
        InputDevice keyboard = new Keyboard();
        Display monitor = new Monitor();

        Computer computer = new Computer(keyboard, monitor);
        computer.operate();
    }
}
