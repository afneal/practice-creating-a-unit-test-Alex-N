package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AgeCalculatorTest {
   /* The test class mirrors the name of the class being tested (with Test at the end)
    The test method name clearly describes what is being tested
    The test can run independently and doesn’t rely on other tests
    There is at least one test for the normal (“happy path”) case
    There is at least one test for an edge case or unusual input
    The test uses appropriate assertions to verify behavior */


@Test
    public void testPositive() {
    AgeCalculator calculator = new AgeCalculator();
    int yearsLeft = calculator.calculate(100,30);
    assertEquals(70, yearsLeft);
}
@Test
    public void testNegativeCase() {
    AgeCalculator calculator = new AgeCalculator();
    int yearsLeft = calculator.calculate(100, 103);
    assertEquals(-1, yearsLeft);
}
@Test
    public void testEdgeCaseNegativeAge() {
    AgeCalculator calculator = new AgeCalculator();
    int yearsLeft = calculator.calculate(100,-5);
    assertEquals(-1, yearsLeft);
}
@Test
    public void testEdgeCaseNegativeMax() {
    AgeCalculator calculator = new AgeCalculator();
    int yearsLeft = calculator.calculate(-100,50);
    assertEquals(-1, yearsLeft);
}
}
