package javaTraining;

public class ifSample {
    public static void main(String[] args) {
        var a = 5;
        if (a < 3) {
            System.out.println("小さい");
        } else {
            System.out.println(("大きい"));
        }

        var b = 35;
        switch (b) {
            case 1, 5 -> System.out.println("A");
            case 22 -> System.out.println("B");
            case 33 -> System.out.println("C");
            default -> throw new IllegalStateException("Unexpected value: " + b);
        }


    }
}
