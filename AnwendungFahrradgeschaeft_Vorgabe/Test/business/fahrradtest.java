package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import static org.junit.jupiter.api.Assertions.*;

class fahrradtest {

	Fahrrad f;
	String arr[] = { "hello" };

	@BeforeEach
	void setUp() throws Exception {

		this.f = new Fahrrad("name", "2", "fahrradtyp", 'H', arr);

	}

	@AfterEach
	void tearDown() throws Exception {
		this.f = null;

	}

	@Test
	void test() {

		assertTrue(() -> f.getName().equals("name"));

	}

	@Test
	void test1() {
		assertFalse(() -> f.getName().equals("QUERENNBURGASDFSDAS"));
	}

	@Test
	void test2() {
		assertThrows(IllegalArgumentException.class, () -> new Fahrrad("name", "2", "fahrradtyp", 'H', null));
	}

	@Test
	void test3() {
		assertEquals("name", f.getName());
	}
}
