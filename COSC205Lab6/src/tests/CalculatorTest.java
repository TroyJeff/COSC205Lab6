package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

import other.Calculator;

public class CalculatorTest {
	Calculator calc = new Calculator();
	int val;
	
	// add() tests
	@Test
	public void twoPlustwoEqualsfour() {
		val = calc.add(2, 2);
		assertEquals(4, val);
	}
	
	@Test
	public void minusTwoPlusMinusTwoIsMinusFour() {
		val = calc.add(-2, -2);
		assertEquals(-4, val);
	}
	
	@Test
	public void zeroPluszeroEqualszero() {
		val = calc.add(0, 0);
		assertEquals(0, val);
	}
	
	@Test
	public void additionOverflowTestPositive() {
		assertThrows(ArithmeticException.class, 
				() -> {
					calc.add(2147483647, 20);
				});
	}
	
	@Test
	public void additionOverflowTestNegative() {
		assertThrows(ArithmeticException.class, 
				() -> {
					calc.add(-2147483647, -20);
				});
	}
	
	@Test
	public void tenPlusMinusFiveEqualsFive() {
		val = calc.add(10, -5);
		assertEquals(5, val);
	}
	
	@Test
	public void twentyPluszeroEqualsTwenty() {
		val = calc.add(20, 0);
		assertEquals(20, val);
	}
	
	// subtract() tests
	@Test
	public void negativeTwoMinusNegativeTwoEqualsZero() {
		val = calc.subtract(-2, -2);
		assertEquals(0, val);
	}
	
	@Test
	public void tenMinusFiveEqualsFive() {
		val = calc.subtract(10, 5);
		assertEquals(5, val);
	}
	
	@Test
	public void fiveMinusNegativeThreeEqualsEight() {
		val = calc.subtract(5, -3);
		assertEquals(8, val);
	}
	
	@Test
	public void negativeTwoMinusTwoEqualsNegativeFour() {
		val = calc.subtract(-2, 2);
		assertEquals(-4, val);
	}
	
	@Test
	public void zeroMinusZeroEqualsZero() {
		val = calc.subtract(0, 0);
		assertEquals(0, val);
	}
	
	@Test
	public void subtractionOverflowTest() {
		assertThrows(ArithmeticException.class, 
				() -> {
					calc.subtract(-2147483647, 20);
				});
	}
	
	// multiply() tests
	@Test
	public void twoTimesTwoEqualsFour() {
		val = calc.multiply(2, 2);
		assertEquals(4, val);
	}
	
	@Test
	public void tenTimesNinetyEqualsNinehundred() {
		val = calc.multiply(10,  90);
		assertEquals(900, val);
	}
	
	@Test
	public void fiveTimesZeroEqualsZero() {
		val = calc.multiply(5, 0);
		assertEquals(0, val);
	}
	
	// divide() tests
	@Test
	public void tenDividedByTwoEqualsFive() {
		val = calc.divide(10, 2);
		assertEquals(5, val);
	}
	
	@Test
	public void negativeSixtyDividedByTenEqualsNegativeSix() {
		val = calc.divide(-60, 10);
		assertEquals(-6, val);
	}
	
	@Test
	public void divideByZeroException() {
		assertThrows(ArithmeticException.class, 
				() -> {
					calc.divide(25, 0);
				});
	}
	
	@Test
	public void fiftyDividedByZeroEqualsZero() {
		val = calc.divide(0, 50);
		assertEquals(0, val);
	}
}
