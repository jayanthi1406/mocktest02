
package com.example.mocktest02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppTest {

    private int accountNumber;
    private int pin;
    private double balance;

    @BeforeEach
    public void setUp() {
        accountNumber = 123456;
        pin = 1234;
        balance = 10000.0;
    }

    // ATM Operations

    public boolean login(int accNo, int enteredPin) {
        return accountNumber == accNo && pin == enteredPin;
    }

    public double checkBalance() {
        return balance;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        balance -= amount;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }
        balance += amount;
    }

    public void changePin(int oldPin, int newPin) {
        if (pin != oldPin) {
            throw new IllegalArgumentException("Incorrect old PIN");
        }
        pin = newPin;
    }

    // Test 1: Valid Login
    @Test
    public void testValidLogin() {
        assertTrue(login(123456, 1234));
    }

    // Test 2: Invalid Login
    @Test
    public void testInvalidLogin() {
        assertFalse(login(123456, 9999));
    }

    // Test 3: Check Balance
    @Test
    public void testCheckBalance() {
        assertEquals(10000.0, checkBalance());
    }

    // Test 4: Withdraw Money
    @Test
    public void testWithdrawMoney() {
        withdraw(2000);
        assertEquals(8000.0, checkBalance());
    }

    // Test 5: Insufficient Balance
    @Test
    public void testInsufficientBalance() {
        assertThrows(IllegalArgumentException.class,
                () -> withdraw(15000));
    }

    // Test 6: Deposit Money
    @Test
    public void testDepositMoney() {
        deposit(3000);
        assertEquals(13000.0, checkBalance());
    }

    // Test 7: Negative Deposit
    @Test
    public void testNegativeDeposit() {
        assertThrows(IllegalArgumentException.class,
                () -> deposit(-500));
    }

    // Test 8: Change PIN
    @Test
    public void testChangePin() {
        changePin(1234, 5678);
        assertTrue(login(123456, 5678));
    }
}
