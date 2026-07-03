package api.endpoints;

import java.io.File;
import java.io.FileInputStream;
import java.util.ResourceBundle;

import api.payload.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;


public class PetEndPoints {

	
	static ResourceBundle getURL()
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response create_pet(Pet payload)
	{
		String post_pet_url=getURL().getString("pet_post_url");
		Response response = given()
				             .contentType(ContentType.JSON)
				             .accept(ContentType.JSON)
				             .body(payload)
				            .when()
				             .post(post_pet_url);
		return response;
	}
	// Upload photo using Pet Id
	public static Response upload_photo_pet(int id)
	{
		File file = new File("src/test/resources/photo1.jpg");
		String upload_photo_pet_id=getURL().getString("pet_upload_photo_url");
		Response response = given()
				             .pathParam("petId", id)
				             .contentType("multipart/form-data")
				             .accept("application/json")
//				             .multiPart("additionalMetadata", metadata)
//				             .multiPart("file", new File(filePath))
				             .multiPart("additionalMetadata", "photo")
				             .multiPart("file", file)
				            .when()
				             .post(upload_photo_pet_id);
		return response;
	}
	
	public static Response update_pet(Pet payload)
	{
		String update_pet_info=getURL().getString("pet_update_url");
		Response response = given()
				            .contentType(ContentType.JSON)
	                        .accept(ContentType.JSON)
	                        .body(payload)
	                       .when()
	                         .put(update_pet_info);
		return response;
				
	}
	
	
	public static Response get_findbyStatus()
	{
		String findbyStatus_info=getURL().getString("pet_get_findbystatus");
		Response response = given()
				            .queryParam("status", "available")
				            .when() 
				              .get(findbyStatus_info);
		return response;
	}
	
	public static Response get_by_petid(int id)
	{
		String get_by_petid = getURL().getString("pet_get_by_id");
		Response response = given()
				             .pathParam("petId", id)
				            .when()
				              .get(get_by_petid);
		return response;
	}
	
	public static Response update_petbyid(int id,String name, String status)
	{
		String update_petid_info=getURL().getString("pet_update_url_byid");
		Response response = given()
				             .contentType("application/x-www-form-urlencoded")
				             .accept(ContentType.JSON)
				             .pathParam("petId", id)
				             .formParam("name", name)
				             .formParam("status", status)
				             
				            .when()
				              .post(update_petid_info);
		return response;
	}
	
	public static Response delete_petbyid(int id)
	{
		String delete_petid_info=getURL().getString("pet_update_url_byid");
		Response response = given()
				           
				             .pathParam("petId", id)
				             
				             
				            .when()
				              .delete(delete_petid_info);
		return response;
	}
}
