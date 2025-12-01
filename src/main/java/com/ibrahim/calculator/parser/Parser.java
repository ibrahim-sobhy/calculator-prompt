package com.ibrahim.calculator.parser;

import java.util.Deque;
import java.util.Objects;

public sealed interface Parser permits ExpressionParser, TermParser, FactorParser {
    float parse(Deque<String> tokens);
    default boolean isValid(String token) {
        if (Objects.isNull(token)) {
            return false;
        }
        return token.matches("-?\\d+(\\.\\d+)?|[+*/()-]");
    }
}
