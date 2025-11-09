package javaTraining;

public class Repeat {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
        }

        for (int i = 0; i < 3; i++) {
            System.out.println("こんにちは！！\n");
        }

        for (int n = 0; n < 10; n++) {
            System.out.println(n);
        }

        for (int j = 0; j < 10; j++) {
            if (j % 2 == 0) {
                System.out.println("これは偶数です");
                continue;
            }
            System.out.println(j);
        }

        for (int j = 0; j < 4; j++) {
            if (j == 2) {
                System.out.println("おしまい");
                break;
            }
            System.out.println(j);
        }

        for (int i = 1; i < 6; i++) {
            for (int j = 1; j < 10; j++) {
                System.out.printf("%2d | ", i * j);
            }
            System.out.println();
        }

        for (int i = 0; i < 5; i++) {
            System.out.print("0".repeat(i));
            System.out.println();
        }
    }
}
