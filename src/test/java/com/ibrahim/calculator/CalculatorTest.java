package com.ibrahim.calculator;

import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.ibrahim.calculator.parser.ExpressionParser;
import com.ibrahim.calculator.tokenizer.ArithmeticIntegerTokenizer;
import org.junit.jupiter.params.provider.ValueSource;

class CalculatorTest {

    @DisplayName("Calculate expression")
    @ParameterizedTest
    @CsvSource( {
            "2 + 3, 5",
            "3*2 + 1, 7",
            "3*-2 + 6, 0",
            "-3*-4+5*6/2-7, 20",
            "0, 0",
            "--3, 3",
            "1000000+1, 1000001",
            "3+2, 5"
    })
    void testCalculate(String expression, float expected) {
        // Arrange
        var tokenizer = new ArithmeticIntegerTokenizer();
        var parser = new ExpressionParser();
        var calculator = new Calculator(tokenizer, parser);

        // Act
        var result = calculator.calculate(expression);

        // // Assert
        assertEquals(expected, result);
    }

    @DisplayName("Calculate expression with invalid input")
    @ParameterizedTest
    @ValueSource(strings = {
            "invalid",
            "2++3",
            "3*/2",
            "4+",
            "*5",
            "6//2",
            "7--",
            "8+-",
            "",
            " ",
            "2 + (3",
            "3 + )2",
            "2 + 3a",
            "2 + @3",
            "2 + 3.5.6"
    })
    void testInvalidCalculateInput(String expression) {
        var tokenizer = new ArithmeticIntegerTokenizer();
        var parser = new ExpressionParser();
        var calculator = new Calculator(tokenizer, parser);

        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate(expression);
        });
    }
}
