package myp;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AtmTest {

	@Test
	public void testlogin() {
		Atm a = new Atm();
		assertTrue(a.login("1234"));
			
	}

    public void testwithdrawl() {
    	Atm a = new Atm();
    	assertTrue(a.withdrawl(2000));
    	assertEquals(8000,a.getBalance(),0.01);
    }
    public void testdeposit() {
    	Atm a = new Atm();
    	assertTrue(a.deposit(2000));
    	assertEquals(8000,a.getBalance(),0.01);
    }
}
