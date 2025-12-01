package com.ibrahim.calculator.parser;

public class ParserFactory {

    public static Parser createExpressionParser() {
        var expressionParser = new ExpressionParser();
        var factorParser = new FactorParser(expressionParser);
        var termParser = new TermParser(factorParser);
       
        expressionParser.setTermParser(termParser);
        return expressionParser;
    }
}
