package org.json.simple;

import java.util.List;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
      List<MyClass> people = List.of(
    new MyClass("Alice", 30),
    new MyClass("Bob", 17),
    new MyClass("Charlie", 22),
    new MyClass("David", 16),
    new MyClass("Eve", 25)
);

    people.stream()
          .filter(p -> p.getAge() >= 18)
          .sorted(Comparator.comparingInt(MyClass::getAge))
          .forEach(p -> System.out.println(p.getName().toUpperCase()));

    }
}
