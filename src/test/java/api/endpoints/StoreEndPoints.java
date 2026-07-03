package api.endpoints;

import java.util.ResourceBundle;

import api.payload.Store;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndPoints {
	
	
	
	static ResourceBundle getURL()
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response get_store_inventory()
	{
		String get_inventory = getURL().getString("store_get_inventory");
		Response response = given()
				             .when()
				               .get(get_inventory);
		return response;
	}

	public static Response create_store_order_id(Store payload)
	{
		String create_order_id = getURL().getString("store_post_url");
		Response response = given()
				              .contentType(ContentType.JSON)
				              .accept(ContentType.JSON)
				              .body(payload)
				            .when() 
				               .post(create_order_id);
		return response;
		
	}
	
	public static Response get_created_order_id(int id)
	{
		String get_order_id = getURL().getString("store_get_order");
		Response response = given()
				             .pathParam("orderId", id)
				            .when()
				              .get(get_order_id);
		return response;
	}
	
	public static Response delete_store_order_id(int id)
	{
		String delete_order_id=getURL().getString("store_delete_order");
		Response response = given()
				             .pathParam("orderId", id)
				            .when()
				              .delete(delete_order_id);
		return response;
	}
}
