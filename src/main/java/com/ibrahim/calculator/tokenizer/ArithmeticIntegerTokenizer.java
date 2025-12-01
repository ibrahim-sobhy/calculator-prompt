package com.ibrahim.calculator.tokenizer;

public class ArithmeticIntegerTokenizer implements Tokenizer {
    @Override
    public String[] tokenize(String expression) {
        return expression.replaceAll("\\s+", "")
        .split("(?=[-+*/()])|(?<=[-+*/()])");
    }
}
