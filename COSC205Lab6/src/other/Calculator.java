package other;

public class Calculator {
	
	public int add(int a, int b) {
		int result = a + b;
		
		if ((a > 0 && b > 0 && result < 0) || (a < 0 && b < 0 && result > 0)) {
			throw new ArithmeticException("Overflow");
		}
		
		return result;
	}
	
	public int subtract(int a, int b) {
		int result = a - b;
		
		if (a < 0 && b > 0 && result > 0) {
			throw new ArithmeticException("Overflow");
		}
		
		return result;
	}
	
	public int multiply(int a, int b) {
		int result = a * b;
		
		if((a > 0 && b > 0 && result < 0) || (a > 0 && b < 0 && result > 0) || (a < 0 && b > 0 && result > 0) || (a < 0 && b < 0 && result < 0)) {
			throw new ArithmeticException("Overflow");
		}
		
		return result;
	}
	
	public int divide(int a, int b) {
		int result = a / b;
		
		if (a == 0) {
			result = 0;
		}
		
		if (b == 0) {
            throw new ArithmeticException("Cannot divide by 0");
        }
		
		if((a > 0 && b > 0 && result < 0) || (a > 0 && b < 0 && result > 0) || (a < 0 && b > 0 && result > 0) || (a < 0 && b < 0 && result < 0)) {
			throw new ArithmeticException("Overflow");
		}
		
		return result;
	}
}
