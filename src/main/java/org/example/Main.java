package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String s = "Hello";

        Map<String, Long> result = Arrays.stream(s.split(""))
                        .collect(Collectors.groupingBy(ch -> ch, Collectors.counting()));
        System.out.println(result + ", " + s);
    }
}