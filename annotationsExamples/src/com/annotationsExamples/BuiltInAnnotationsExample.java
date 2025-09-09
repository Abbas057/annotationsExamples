package com.annotationsExamples;

/*
 * The @Deprecated annotation is used to mark a class, method or field as deprecated, meaning it should no longer be used. If your code uses deprecated classes, methods or fields, the compiler will give you a warning.
 * The @Override Java annotation is used above methods that override methods in a superclass. If the method does not match a method in the superclass, the compiler will give you an error.
 * The @SuppressWarnings annotation makes the compiler suppress warnings for a given method. For instance, if a method calls a deprecated method, or makes an insecure type cast, the compiler may generate a warning. You can suppress these warnings by annotating the method containing the code with the @SuppressWarnings annotation.
 */

@Deprecated
@SuppressWarnings(value = { "Use Sub class instead" })
class SuperClass{
	public void print() {
		System.out.println("Super class");
	}
}


class SubClass extends SuperClass{
	
	@Override
	public void print() {
		System.out.println("Sub class");
	}
	
}
public class BuiltInAnnotationsExample {

	public static void main(String[] args) {
		
		SuperClass s1 = new SuperClass();
		s1.print();
		

	}

}
