package tr.edu.medipol.yova;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@Test
	void testAdd() {
		int result = Calculator.add(2, 20);
		assertEquals(22, result);
	}

	@Test
	void testSubtract() {
		int result = Calculator.subtract(2, 20);
		assertEquals(-18, result);
	}

	@Test
	void testMultiply() {
		int result = Calculator.multiply(2, 20);
		assertEquals(40, result);
	}

}
