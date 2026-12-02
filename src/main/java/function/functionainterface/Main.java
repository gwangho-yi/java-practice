package function.functionainterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 *
 */
public class Main {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>(List.of("aaaa", "aa", "aaa", "a"));

        // 자바 7까지
        list.sort(new Comparator<String>() {
            @Override
            public int compare(
                String a,
                String b
            ) {
                return a.length() - b.length();
            }
        });

        System.out.println(list);

        list.sort(Comparator.comparingInt(String::length));
    }


}
