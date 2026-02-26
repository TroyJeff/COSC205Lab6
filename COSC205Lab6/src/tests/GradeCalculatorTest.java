package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.*;

import other.GradeCalculator;

public class GradeCalculatorTest {
	
	GradeCalculator calc = new GradeCalculator();
	String grade = "";
	
	// out of bounds tests
	@Test
	public void negativeNumberReturnException() {
		assertThrows(IllegalArgumentException.class, 
				() -> {
					calc.calculate(-10);
				});
	}
	
	@Test
	public void scoreAbove100ReturnException() {
		assertThrows(IllegalArgumentException.class, 
				() -> {
					calc.calculate(500);
				});
	}
	
	// correct grade values within range tests
	@Test
	public void scoreBetween0And50IsF() {
		grade = calc.calculate(25);
		assertEquals("F", grade);
	}
	
	@Test
	public void scoreBetween50And55isD() {
		grade = calc.calculate(52);
		assertEquals("D", grade);
	}
	
	@Test
	public void scoreBetween55And60isCMinus() {
		grade = calc.calculate(57);
		assertEquals("C-", grade);
	}
	
	@Test
	public void scoreBetween60And64isC() {
		grade = calc.calculate(62);
		assertEquals("C", grade);
	}
	
	@Test
	public void scoreBetween64And68isCPlus() {
		grade = calc.calculate(66);
		assertEquals("C+", grade);
	}
	
	@Test
	public void scoreBetween68And72isBMinus() {
		grade = calc.calculate(70);
		assertEquals("B-", grade);
	}
	
	@Test
	public void scoreBetween72And76isB() {
		grade = calc.calculate(74);
		assertEquals("B", grade);
	}
	
	@Test
	public void scoreBetween76And80isBPlus() {
		grade = calc.calculate(78);
		assertEquals("B+", grade);
	}
	
	@Test
	public void scoreBetween80And85isAMinus() {
		grade = calc.calculate(83);
		assertEquals("A-", grade);
	}
	
	@Test
	public void scoreBetween85And90isA() {
		grade = calc.calculate(87);
		assertEquals("A", grade);
	}
	
	@Test
	public void scoreBetween90And100isAPlus() {
		grade = calc.calculate(95);
		assertEquals("A+", grade);
	}
	
	// boundary value tests
	@Test
	public void UpperBoundIsAPlus() {
		grade = calc.calculate(100);
		assertEquals("A+", grade);
	}
	
	@Test
	public void OverUpperBoundBy01IsException() {
		assertThrows(IllegalArgumentException.class, 
				() -> {
					calc.calculate(100.01);
				});
	}
	
	@Test
	public void JustBelowUpperBoundIsAPlus() {
		grade = calc.calculate(99.99);
		assertEquals("A+", grade);
	}
	
	@Test
	public void LowerBoundAPlusGetsAPlus() {
		grade = calc.calculate(90);
		assertEquals("A+", grade);
	}
	
	@Test
	public void JustAboveLowerBoundAPlus() {
		grade = calc.calculate(90.01);
		assertEquals("A+", grade);
	}
	
	@Test
	public void JustBelowLowerBoundAPlus() {
		grade = calc.calculate(89.99);
		assertEquals("A", grade);
	}
	
	@Test
	public void UpperBoundAGetsA() {
		grade = calc.calculate(89);
		assertEquals("A", grade);
	}
	
	@Test
	public void JustBelowUpperBoundAGetsA() {
		grade = calc.calculate(88.99);
		assertEquals("A", grade);
	}
	
	@Test
	public void LowerBoundAGetsA() {
		grade = calc.calculate(85);
		assertEquals("A", grade);
	}
	
	@Test
	public void JustAboveLowerBoundAGetsA() {
		grade = calc.calculate(85.01);
		assertEquals("A", grade);
	}
	
	@Test
	public void JustBelowLowerBoundAGetsAMinus() {
		grade = calc.calculate(84.99);
		assertEquals("A-", grade);
	}
	
	@Test
	public void UpperBoundAMinusGetsAMinus() {
		grade = calc.calculate(84);
		assertEquals("A-", grade);
	}
	
	@Test
	public void JustBelowUpperBoundAMinusGetsAMinus() {
		grade = calc.calculate(83.99);
		assertEquals("A-", grade);
	}
	
	@Test
	public void LowerBoundAMinusGetsAMinus() {
		grade = calc.calculate(80);
		assertEquals("A-", grade);
	}
	
	@Test
	public void JustAboveLowerBoundAMinusGetsAMinus() {
		grade = calc.calculate(80.01);
		assertEquals("A-", grade);
	}
	
	@Test
	public void JustBelowLowerBoundAMinusGetsBPlus() {
		grade = calc.calculate(79.99);
		assertEquals("B+", grade);
	}
	
	@Test
	public void UpperBoundBPlusGetsBPlus() {
		grade = calc.calculate(79);
		assertEquals("B+", grade);
	}
	
	@Test
	public void JustBelowUpperBoundBPlusGetsBPlus() {
		grade = calc.calculate(78.99);
		assertEquals("B+", grade);
	}
	
	@Test
	public void LowerBoundBPlusGetsBPlus() {
		grade = calc.calculate(76);
		assertEquals("B+", grade);
	}
	
}

