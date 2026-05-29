package resources;

import java.io.FileInputStream;   
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
 //utils class me saari common utility rakhi jo baar baar use hongi stepdefinition me reusable code bol sakte h0

public class Utils {  // log().all() ki tarah addfilter aur printstream use karke request response ko alag file logging.text me print karna
	
	static RequestSpecification req;
	
	public RequestSpecification requestSpecification() throws IOException
	{
		if(req==null)                    //if else use kiya kyukyi example table ki 1 2 3 4... row ke liye  alag alag logg dekhne ke liye logging.txt me agar nhi use karoge to bs ek data dikhega latest vaala jo phle vaale ko override karke aa jayega sab row ka nhi dikhega data isliye req ko uper static bhi banao
		{
			PrintStream log= new PrintStream(new FileOutputStream("logging.text"));                //print karne ke liye logs ko printstream and fileoutputstream generated log ko file (logging.text)format me automaticallu conert runtime me
		
		//RequestSpecBuilder and ResponseSpecBuilder
		 req=new RequestSpecBuilder().setBaseUri(getGlobalValues("baseUrl")).addQueryParam("key", "qaclick123")
			.addFilter(RequestLoggingFilter.logRequestTo(log))                     //requestloggingfilter aplied hoga obj req per jisse isme saari logging request store ho jayegi logRequest log mestore karega logging info
			.addFilter(ResponseLoggingFilter.logResponseTo(log))                    //similarly response ke liye bhi
			.setContentType(ContentType.JSON).build();
	
	        return req;
	}
		
		else return req;  //ye vaala req return kiya example table ke second row data ya uske baad 3 4 koi bhi row ke liye
	}
	
	
	public static String getGlobalValues(String key) throws IOException                               //yahan key ki value getGlobalvalues("baseurl") se mili
	{
		Properties prop = new Properties();                                 // kisi bhi properties file ko access karne ke liye class .properties file ko access karne ke liye
		FileInputStream file= new FileInputStream("C:\\Users\\pranjal\\restassured\\APIFramwork\\src\\test\\java\\resources\\global.properties");               //yahan kebal path vaali file ko read karna hai isliye fileinputstream not fileoutptstrea
		prop.load(file);                                    //jo file fileinputstream se read ki hai usse properties class ke object ko link kar diya by load method of properties class
		return prop.getProperty(key);                     //ye value return ho jayegi setBaseUri()  me
	}

	public String getJsonPath(Response respose,String key)
	{
		String resp= respose.asString();
		JsonPath js = new JsonPath(resp);
		return js.get(key).toString();
	}
}
