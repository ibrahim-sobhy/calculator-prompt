package com.ibrahim.calculator;

import com.ibrahim.calculator.parser.Parser;
import com.ibrahim.calculator.tokenizer.Tokenizer;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Objects;

public final class Calculator {

    private final Tokenizer tokenizer;
    private final Parser parser;

    public Calculator(Tokenizer tokenizer, Parser parser) {
        this.tokenizer = tokenizer;
        this.parser = parser;
    }


    public float calculate(String expression) {
        var tokens = tokenizer.tokenize(expression);

         if (!parser.areParenthesesBalanced(tokens)) {
             throw new IllegalArgumentException("Parentheses are not balanced");
         }
        return parser.parse(new ArrayDeque<>(Arrays.asList(tokens)));
    }
}
