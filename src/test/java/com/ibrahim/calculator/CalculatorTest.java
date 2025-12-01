package com.ibrahim.calculator;

import com.ibrahim.calculator.parser.ParserFactory;
import com.ibrahim.calculator.tokenizer.ArithmeticIntegerTokenizer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
            "3+2, 5",
            "(3+2),5",
            "(2+3)*4, 20",
            "((2+3)*4)/2, 10",
            "3 + (4 * 2), 11",
            "((3+2)) + ((1+1)), 7",
            "(((((1+1))))), 2",
            "((2+3)*(4-2)), 10",
            "((2)), 2",
            "((2+3)*((4-2))/2), 5"
    })
    void testCalculate(String expression, float expected) {
        // Arrange
        var tokenizer = new ArithmeticIntegerTokenizer();
        var parser = ParserFactory.createExpressionParser();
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
             "2 + 3.5.6",
             "(",
             ")",
             "(()",
             "())",
             "((2+3)",
             "2+3)",
             "((2+3)) + (1+1",
             "((2+3)*4))",
             "((2+3)*(4-2)"
    })
    void testInvalidCalculateInput(String expression) {
        var tokenizer = new ArithmeticIntegerTokenizer();
        var parser = ParserFactory.createExpressionParser();
        var calculator = new Calculator(tokenizer, parser);

        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate(expression);
        });
    }
}
