package stepDefinations;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pogo.Location;
import pogo.addPlace;
import resources.APIResource;
import resources.Testdatabuild;
import resources.Utils;

public class stepdef   extends Utils{    //yahan testdatabuild ki tarah obj nhi banaya balki extend kiya Utils class ko kyuki ye class boht jada use hogi yahan
	RequestSpecification res;
	ResponseSpecification resres;
	Response respose;
	
	static String place_id;     //static isliye lagaya kyukki feature file me 2nd scenario line 18 ko same placeid pass karni h jo phle scenariooutline me genrate hogi kyukyi static me value ekbaar hi aasign hoti h agar static nhi lagaya to null pass hogi 2nd time me
	
Testdatabuild data = new Testdatabuild();  // yahan testdatabuild ka obj banaya uske data method ko access karne ko jisse res=...me body me p ki jagah return value lene ko
	
@Given("add place payload with {string} {string} {string}")
public void add_place_payload_with(String name, String language, String address) throws IOException {
	
resres=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();

 res=given().spec(requestSpecification()).body(data.addPlacePayload(name,language,address));  //testdatabuild se payload vaala method body me aur requestspecification method utils class ka spec me pass kiya yahan ojb ki jarurat nhi kyuki extend hi kar liya

}

@When("user calls {string} with {string} http request")
public void user_calls_with_http_request(String resource, String method)  {
	
	//constructor of APIResource will be called with value of resource which you pass by valueOf method
	APIResource resourceApi=APIResource.valueOf(resource);       //APIResource.valueOf(resource) resource se resource nikalega aur APIResorce obj me store karega yahan new operator se obj nhi banaya kyuki constructor access karna hai APIResource ka vo bhi uske teeno method addPlaceApi getplaceapi deleteplaceapi access karne hain eksath isliye valueof method use kiya jo ye kaam karega
	System.out.println(resourceApi.getResource());
	
	if(method.equalsIgnoreCase("post"))
	 respose = res.when().post(resourceApi.getResource())  ;   //yahan post me hardcoded resourse ki jagah ab ye dynamic use kiya
	else if (method.equalsIgnoreCase("get"))	
		 respose = res.when().get(resourceApi.getResource())  ; 
}

@Then("the API call got success with status code {int}")
public void the_api_call_got_success_with_status_code(Integer int1) {
	assertEquals(respose.getStatusCode(), 200);
  
}

@Then("{string} in response body is {string}")    // ye same method kaam karega dono ke liye line 7 aur 8 of feature file status and scope isliye only one method then
public void in_response_body_is(String key, String value) {
	
	
	assertEquals(getJsonPath(respose,key),value);    //key value string nhi hogi to string me convervt to compare with value (ok)  yaham utils ka getJsonPath method call kiya json funtion access karne ko
    
}


@Then("verify place_id created maps to {string} using {string}")
public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
 
	//requestspec
	 place_id=getJsonPath(respose,"place_id");    //yahan place_id nikala response se getJsonPath method se jo utils class me hai aur usse string me convert kiya kyuki place_id string me hoga
	res=given().spec(requestSpecification()).queryParams("place_id", place_id);
	
	user_calls_with_http_request( resource,  "GET");           // yahan uper vaala line 53 vaala get method call kar liya usme hi h get code dowara nhi likhna  getPlaceAPI pass kiya h feature file line 9 me vahi hai ye get kyukyi get execute karna hai to direct GET method likh sakte hain
	String actualName=getJsonPath(respose,"name");       //yahan utility ka jsonpath method call aur name extract kar liya jo actual name hai
	assertEquals(actualName,expectedName);             //uper vaala actualname aur jo feature file lin no 9 se send kiya dono compare kiye
}

@Given("deleteplace payload")
public void deleteplace_payload() throws IOException {
   res=given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));  //testdatabuild ke obj data se iss class ka method deleteplacepayload call kiya body me deleteplaceapi ka payload send karne ke liye with dynamic place id send karke
}

}





