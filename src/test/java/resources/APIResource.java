package resources;
//enum class is a special class in java which has collection of constants and methods to access those constants, it is used to define a set of named constants that can be
//used to represent a fixed number of values. It provides a way to group related constants together and can be used to improve code readability and maintainability. 
//In this code snippet, we have defined an enum class called APIResource which contains three constants representing different API endpoints for adding, getting, and 
//deleting a place. Each constant is associated with a specific resource path, and the class provides a constructor to initialize the resource path and a method to
//retrieve it. This allows us to easily manage and access the API endpoints in our code.

public enum APIResource {   //ye ek enum class banai
	
	addPlaceAPI("/maps/api/place/add/json"),   //jo bhi karna  add get delete vo method likhe with resourse passed , se sepatare karo last me semicolon
	getPlaceAPI("/maps/api/place/get/json"),
	deletePlaceAPI("/maps/api/place/delete/json");
	
	private String resource;
	
	APIResource(String resource)                 //ye constructor banaya class ka jo teeno uper vaale method ke liye kaam karega resource value feature file placevalidation se string resource stepdefnition vaale me aayi ur vahan se yahan aayi
	{
		this.resource=resource;   //this . use kiya jisse ye class level resourse me store ho jaye aur dusre method neeche vaale me bhi access ho jaye aur return ho jaye vahan se
	}
	
	public String getResource()
	{
		return resource;     //stedefinition me getresourse call kiya aur ye return value recive kar li
	}

}
