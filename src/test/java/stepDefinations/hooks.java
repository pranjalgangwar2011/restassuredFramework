package stepDefinations;

import java.io.IOException;

import io.cucumber.java.Before;

public class hooks {
	
	@Before("@deletePlace")             //yahan @deletePlace dene se bol rhe hain ki @deletePlace vaale tag se phle ye method chalao
	public void beforescenario() throws IOException
	{
		//write a code here that will give you place id
		//execute this code only when place id is null    mtlb agar saare testcase scenario eksath chala rhe hain to phle scenario ke pass place id hogi hi
	
	
	stepdef m = new stepdef();    //yahan step def ka obj bana rhe stepdef ke method access karne ke liye jisse dowara code na likhna pade aage hum ye kar rhe hain ki kebal @deleteplace chalane ke liye bhi place id to chhahiye hi to yahan ek api add kiya uska place id get karke phir vo pass ho jayegi deleteplace me to isse separatly chal jayega kebal deleteplac
	
	if(stepdef.place_id==null)   //kyuki place_id static rakhi h stedef me isliye obj m se na call karke direct classname se kiya
	{
	m.add_place_payload_with("rahulset", "french", "asia");
	m.user_calls_with_http_request("addPlaceAPI", "POST");
	m.verify_place_id_created_maps_to_using("rahulset", "getPlaceAPI");
	}

}}
