package de.volodymyr.learning;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String> sampleList = List.of(
                "kevin", "john", "jessy", "mike", "linus", "magnus",
                "kevin", "john", "jessy", "mike", "linus", "magnus",
                "kevin", "john", "jessy", "mike", "linus", "magnus"
        );

        System.out.println(TaskApp.capitalization(sampleList));

        TaskApp.printStatus();
    }
}