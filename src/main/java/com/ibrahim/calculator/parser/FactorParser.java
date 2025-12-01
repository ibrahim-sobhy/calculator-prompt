package com.ibrahim.calculator.parser;

import java.util.Deque;

// factor -> number | - number
public final class FactorParser implements Parser {

    @Override
    public float parse(Deque<String> tokens) {
        var token = tokens.poll(); // consume the first token

        if (!isValid(token)) {
            throw new IllegalArgumentException("Invalid token: " + token);
        } 

        // Unary minus
        if (token.equals("-")) {
            return -parse(tokens);
        }

        // Token is just a number
        return Float.parseFloat(token);
    }

}
