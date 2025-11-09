package javaTraining;

import java.io.IOException;

public class Meiro {
    record Position(int x, int y) {}

    public static void main(String[] args) throws IOException {
        int[][] map = {
                {1, 1, 1, 1, 1, 1},
                {0, 1, 1, 1, 1, 1},
                {0, 0, 0, 0, 1, 1},
                {1, 0, 1, 0, 1, 0},
                {1, 1, 1, 1, 1, 1}
        };

        var current = new Position(1, 1);
        var goal = new Position(4, 3);

        for (;;) {
            // 画面描画
            for (int y = 0; y < map.length; y++) {
                for (int x = 0; x < map[y].length; x++) {
                    if (y == current.y() && x == current.x()) {
                        System.out.print("P");
                    } else if (map[y][x] == 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(".");
                    }
                }
                System.out.println();
            }

            if (current.equals(goal)) {
                System.out.println("ゴール！");
                break;
            }

            int ch = System.in.read();

            var next = switch (ch) {
                case 'a' -> new Position(current.x() - 1, current.y());
                case 'w' -> new Position(current.x(), current.y() - 1);
                case 's' -> new Position(current.x(), current.y() + 1);
                case 'z' -> new Position(current.x() + 1, current.y());
                default -> current;
            };

            // 境界チェック & 壁チェック
            if (next.y() >= 0 && next.y() < map.length &&
                    next.x() >= 0 && next.x() < map[0].length &&
                    map[next.y()][next.x()] == 0) {
                current = next;
            }

            System.in.read(); // 改行を消費
        }
    }
}
