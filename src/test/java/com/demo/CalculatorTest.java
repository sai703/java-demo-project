package com.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void testAddition(){

        Assertions.assertEquals(15,calculator.add(10,5));

    }

    @Test
    void testSubtraction(){

        Assertions.assertEquals(5,calculator.subtract(10,5));

    }

    @Test
    void testMultiplication(){

        Assertions.assertEquals(50,calculator.multiply(10,5));

    }

    @Test
    void testDivision(){

        Assertions.assertEquals(2,calculator.divide(10,5));

    }

}