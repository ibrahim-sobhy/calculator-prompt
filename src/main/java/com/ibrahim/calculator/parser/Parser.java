package com.ibrahim.calculator.parser;

import java.util.ArrayDeque;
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

    default boolean areParenthesesBalanced(String[] tokens) {
        var stack = new ArrayDeque<String>();
        for( String token : tokens) {
            if( token.equals("(") ) {
                stack.push(token);
            }
            if ( token.equals(")") ) {
                var popped = stack.poll();
                if (Objects.isNull(popped)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
