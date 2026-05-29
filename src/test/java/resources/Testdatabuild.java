package resources;

import java.util.ArrayList;
import java.util.List;

import pogo.Location;
import pogo.addPlace;

public class Testdatabuild {
	
	public pogo.addPlace addPlacePayload(String name, String language, String address)
	{
		addPlace p=new addPlace();  //yahan addplace class jo main pgo class h uska obj banaya jisse hum saree variables ki value set karenge send karne ke liye as java obj
        //iss p yani main pogo ka obj hi given ki body me pass karna h jisse poora json pass ho jayega body me
p.setAccuracy(50);
p.setName(name);
p.setPhone_number("(+91)9838933937");

List<String> mylist=new ArrayList<>();
mylist.add("shoe park");
mylist.add("shop");
p.setTypes(mylist);  // isme ye method ko lest obj chahiye to kyuki 2 string list h to uper list ka obj banaya isme send karne ko

Location l = new Location();
l.setLat(-38.383494);
l.setLng(33.427362);
p.setLocation(l); //ab yahan location class ka obj expect kar raha ye method to uper location class ka obj banaya pass karne ko
 return p;
	
	}
	
	public  String deletePlacePayload(String placeid)
	{
		return "{\r\n  \"place_id\":\""+placeid+"\"\r\n}";     //postmen ki delete request se json body se place id uthai in json format usko jsonescape se online json to json string me convert kiya phir yahan return ke baad paste kiya per usme ki hardcoded place id ko varaibale placeid se replace kiya jo stepdef se pass ki hai
	}

}

