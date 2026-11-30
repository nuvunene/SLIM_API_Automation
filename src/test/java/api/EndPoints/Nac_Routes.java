package api.EndPoints;

public class Nac_Routes {

	
	public static String baseUrl="https://petstore.swagger.io/v2";
	
	//user Module
	public static String postuUrl=baseUrl+"/user";
	public static String getUrl=baseUrl+"/user/{username}";
	public static String updateUrl=baseUrl+"/user/{username}";
	public static String deleteUrl=baseUrl+"/user/{username}";
	public static String postUrlforListUser=baseUrl+"/user/createWithList";
	public static String getLogin=baseUrl+"/user/login";
	public static String getLogOut=baseUrl+"/user/logout";
	
	
}
