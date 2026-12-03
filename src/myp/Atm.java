package myp;

public class Atm {
private double balance = 10000;
private String PIN = "1234";
public boolean login(String enteredpin) {
	return PIN.equals(enteredpin);
}
public double getBalance() {
	return balance;
}
public boolean withdrawl(double amount) {
	if (amount>0 && amount <= balance) {
		balance -= amount;
		return true;
	}
	return false;
}
public boolean deposit(double amount) {
	if (amount>0) {
		balance += amount;
		return true;
	}
	return false;
}
}
