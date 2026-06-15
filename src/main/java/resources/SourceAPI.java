package resources;

public enum SourceAPI 
{
	AddPlaceAPI("maps/api/place/add/json"),
	GetPlaceAPI("maps/api/place/get/json"),
	DeletePlaceAPI("maps/api/place/delete/json");
	
	private String resource;
	
	SourceAPI(String resource)
	{
		this.resource =  resource;
	}
	
	public String getAPIResource() 
	{
		return resource;
	}
	
}
