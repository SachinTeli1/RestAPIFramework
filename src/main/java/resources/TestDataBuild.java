package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.request.AddPlace;
import pojo.request.Location;

public class TestDataBuild {
	public AddPlace addPlacePayload(String Name, String Address, String Language) {
		AddPlace place = new AddPlace();
		place.setAccuracy(50);
		place.setName(Name);
		place.setPhone_number("(+91) 983 893 3937");
		place.setAddress(Address);
		place.setWebsite("http://google.com");
		place.setLanguage(Language);

		Location loc = new Location();
		loc.setLat(-38.383494);
		loc.setLng(33.427362);

		place.setLocation(loc);

		List<String> myList = new ArrayList<String>();
		myList.add("shoe park");
		myList.add("shop");

		place.setTypes(myList);

		return place;
	}

	public String deletePlacePayload(String placeId)
	{
	    return "{\n" +
	           "\"place_id\":\"" + placeId + "\"\n" +
	           "}";
	}

}
