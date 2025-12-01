package com.ibrahim.calculator.parser;

import java.util.Deque;

// term -> factor ((* | /) factor)*
final class TermParser implements Parser {

    private final Parser factorParser;

    public TermParser() {
        this.factorParser = new FactorParser();
    }

   @Override
    public float parse(Deque<String> tokens) {
        var value =  factorParser.parse(tokens);

        while ( !tokens.isEmpty() 
            && (tokens.peek().equals("*") || tokens.peek().equals("/")) ) {
                var operator = tokens.poll();
                var nextFactor = factorParser.parse(tokens);
                value = operator.equals("*") 
                    ? value * nextFactor 
                    : value / nextFactor;
        }
        return value;
    } 
}