package com.mapit.sup.util;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class SBIPaymentUtil {
	
	 public static Node createUser(Document doc, String id, String firstName, String lastName, String occupation) {
	        
	        Element user = doc.createElement("user");

	        user.setAttribute("id", id);
	        user.appendChild(createUserElement(doc, "firstname", firstName));
	        user.appendChild(createUserElement(doc, "lastname", lastName));
	        user.appendChild(createUserElement(doc, "occupation", occupation));

	        return user;
	    }

	    private static Node createUserElement(Document doc, String name, 
	            String value) {

	        Element node = doc.createElement(name);
	        node.appendChild(doc.createTextNode(value));

	        return node;
	    }


}
