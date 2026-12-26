package demo;

import java.util.List;
import java.util.ArrayList;

public class Hello {
    private int Counter = 0;

    public static void main(String[] args) {
        Hello hello = new Hello();
        hello.run(List.of("alice", "bob"));
    }

    public void run(List<String> names) {
        List<String> result = new ArrayList<>();
        for (String name : names) {
            if (name.length() > 3) {
                result.add(name.toUpperCase());
            }
            Counter++;
        }
        System.out.println(result + " " + Counter);
    }

    static int lengthOrZero(String s) {
        if (s == null) {
            return s.length();
        }
        return 0;
    }

    static boolean isHello(String s) {
        return s == "hello";
    }
}
