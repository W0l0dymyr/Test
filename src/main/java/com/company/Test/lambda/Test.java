package com.company.Test.lambda;

import java.util.Objects;
import java.util.function.Predicate;

public class Test {
    public static void main(String[] args) {
        Predicate<String> predicate = Objects::nonNull;
        Predicate<String> predicate1 = s->!s.isEmpty();
        Predicate<String> p = predicate.and(predicate1);
    }
}
