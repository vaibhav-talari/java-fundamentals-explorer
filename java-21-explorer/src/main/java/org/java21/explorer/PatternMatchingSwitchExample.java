package org.java21.explorer;

public class PatternMatchingSwitchExample {

	static class Account {
		double getBalance() {
			return 0;
		}
	}

	static class SavingsAccount extends Account {
		double getSavings() {
			return 100;
		}
	}

	static class TermAccount extends Account {
		double getTermAccount() {
			return 1000;
		}
	}

	static class CurrentAccount extends Account {
		double getCurrentAccount() {
			return 10000;
		}
	}

	static double getBalanceWithOutSwitchPattern(Account account) {
		double balance = 0;
		if (account instanceof SavingsAccount sa) {
			balance = sa.getSavings();
		} else if (account instanceof TermAccount ta) {
			balance = ta.getTermAccount();
		} else if (account instanceof CurrentAccount ca) {
			balance = ca.getCurrentAccount();
		}
		return balance;
	}

	static double getBalanceWithSwitchPattern(Account account) {
		double result = 0;
		switch (account) {
		case null -> throw new RuntimeException("Oops, account is null");
		case SavingsAccount sa -> result = sa.getSavings();
		case TermAccount ta -> result = ta.getTermAccount();
		case CurrentAccount ca -> result = ca.getCurrentAccount();
		default -> result = account.getBalance();
		}
		;
		return result;
	}

	static String processInputOld(String input) {
		String output = null;
		switch (input) {
		case null -> output = "Oops, null";
		case String s -> {
			if ("Yes".equalsIgnoreCase(s)) {
				output = "It's Yes";
			} else if ("No".equalsIgnoreCase(s)) {
				output = "It's No";
			} else {
				output = "Try Again";
			}
		}
		}
		return output;
	}

	static String processInputNew(String input) {
		String output = null;
		switch (input) {
		case null -> output = "Oops, null";
		case String s when "Yes".equalsIgnoreCase(s) -> output = "It's Yes";
		case String s when "No".equalsIgnoreCase(s) -> output = "It's No";
		case String s -> output = "Try Again";
		}
		return output;
	}
}