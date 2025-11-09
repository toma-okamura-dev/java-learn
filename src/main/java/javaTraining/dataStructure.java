package javaTraining;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class dataStructure {
    public static void main(String[] args) {
        var names = List.of("a", "b", "c"); //拡張for文を使用したlistの処理
        for (String name : names) {
            System.out.println(name);
        }

        var nums = new int[]{1, 2, 4, 5};
        for (int num : nums) { //拡張for文を使用した配列の処理
            System.out.println(num);
        }

        var result = new ArrayList<String>();
        var fruit = List.of("apple", "banana", "grape");
        for (String s : fruit) {
            if (s.length() == 5) {
                result.add(s);
            }
        }
        System.out.println(result);
        for (String s : result) {
            if (s.contains("p")){
                System.out.println(s);
            }
        }
        var check = result.stream().allMatch(s -> s.contains("p")); //Streamを使用した同様の処理
        System.out.println(check);

        var sum = result.stream().collect(Collectors.joining("-"));
        System.out.println(sum);
        result.stream().forEach(s -> System.out.println(s));

        result.stream().map(s -> s.toUpperCase()).forEach(s -> System.out.println(s));

        var strs = List.of("apple","banana","orange","pineapple");
        strs.stream().filter(s -> s.length()>= 6).map(s -> s.toUpperCase()).forEach(s-> System.out.println(s));

    }
}
