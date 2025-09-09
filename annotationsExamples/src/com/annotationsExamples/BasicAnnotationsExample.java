package com.annotationsExamples;

// This java Annotation example shows what java annotations looks like , and where they can be placed in the code

@MyAnnotation
public class BasicAnnotationsExample { 					// Class declaration

	@MyAnnotation
	private String name = "Abbas";						//member variable
	
	
	@MyAnnotation
	public BasicAnnotationsExample()					// constructor
	{
		
	}
	
	@MyAnnotation
	public void printtext(@MyAnnotation String text) {							// method declaration
		
		@MyAnnotation
		String localVar = "Abbas";					 // local variable 
	}
	
	
	@MyAnnotation
	public static void main(@MyAnnotation String[] args) {			// static method
		// TODO Auto-generated method stub

	}

}
