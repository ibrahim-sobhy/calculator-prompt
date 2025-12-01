package com.ibrahim.calculator.parser;

import java.util.Deque;

// factor -> number | ("-" factor) | "(" expression ")"
public final class FactorParser implements Parser {

    private final Parser expressionParser;
    public FactorParser(Parser expressionParser) {
        this.expressionParser = expressionParser;
    }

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

        if ( token.equals("(")) {
            var result = expressionParser.parse(tokens);
            tokens.poll(); // remove )
            return result;
        }

        // Token is just a number
        return Float.parseFloat(token);
    }

}
