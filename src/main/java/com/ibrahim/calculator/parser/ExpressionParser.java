package com.ibrahim.calculator.parser;

import java.util.Deque;

// expression -> term ((+ | -) term)*
public final class ExpressionParser implements Parser {

    private final Parser termParser;

    public ExpressionParser() {
        this.termParser = new TermParser();
    }

    @Override
    public float parse(Deque<String> tokens) {
        var value =  termParser.parse(tokens); 

        while ( !tokens.isEmpty() 
            && (tokens.peek().equals("+") || tokens.peek().equals("-")) ) {
                var operator = tokens.poll();
                var nextTerm = termParser.parse(tokens);
                value = operator.equals("+") 
                    ? value + nextTerm 
                    : value - nextTerm;
        }
        return value;
    }           
}