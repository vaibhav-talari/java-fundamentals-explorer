package org.java25.explorer;

class FlexibleConstructor {

	void main() {
		var emp = new Employee("Alice", 35);
		System.out.println("Person age set: " + emp.age);
	}

}

class Person {
	final int age;

	Person(int age) {
		this.age = age;
	}
}

class Employee extends Person {
	final String name;

	Employee(String name, int age) {
		if (age < 18 || age > 67)
			throw new IllegalArgumentException("Age must be between 18 and 67");
		// super() is no longer required as the first statement in Java 25
		// this ensures the person object is not created
		super(age);
		this.name = name;
	}

}
