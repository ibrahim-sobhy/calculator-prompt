package com.ibrahim.calculator;

import java.util.ArrayDeque;
import java.util.Arrays;

import com.ibrahim.calculator.parser.Parser;
import com.ibrahim.calculator.tokenizer.Tokenizer;

public class Calculator {

    private final Tokenizer tokenizer;
    private final Parser parser;

    public Calculator(Tokenizer tokenizer, Parser parser) {
        this.tokenizer = tokenizer;
        this.parser = parser;
    }


    public float calculate(String expression) {
        var tokens = tokenizer.tokenize(expression);
        return parser.parse(new ArrayDeque<>(Arrays.asList(tokens)));
    }
}
