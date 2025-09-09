package com.annotationsExamples.customAnnotation;

import java.util.jar.Attributes.Name;

@CustomAnnotation(name = "Abbas", tags = { "Java", "Annotation" })
public class CustomAnnotationExample {
	

	
	public void doit( @CustomAnnotation(name = "", tags = { "" }) String name) {
		
	}

//	@CustomAnnotation      This will not be allowed to use annotation here as it is restricted tp use expect type
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
