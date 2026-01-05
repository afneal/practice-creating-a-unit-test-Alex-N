package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AgeCalculatorTest {

@Test
    public void testPositive() {
    AgeCalculator calculator = new AgeCalculator();
    int yearsLeft = calculator.calculate(100,30);
    assertEquals(70, yearsLeft);
}
@Test
    public void testEdgeCase() {
    AgeCalculator calculator = new AgeCalculator();
    int yearsLeft = calculator.calculate(100, 103);
    assertEquals(-1, yearsLeft);
}
}
