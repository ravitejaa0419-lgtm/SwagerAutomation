package api.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.joda.time.Instant;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndPoints;
import api.payload.Store;
import io.restassured.response.Response;

public class StoreTests {

	
	Faker faker;
	Store storePayload;
    public Logger logger;
	
	
	@BeforeClass
	public void setup()
	{
		
		faker = new Faker();
		storePayload = new Store();
		storePayload.setId(faker.idNumber().hashCode());
		storePayload.setPetId(faker.number().numberBetween(1, 100));
//		storePayload.setPetId(faker.idNumber().hashCode());
		storePayload.setQuantity(faker.number().numberBetween(1, 25));
		storePayload.setShipDate(Instant.now().toString());
		storePayload.setStatus("placed");
		storePayload.setComplete(true);
		
		
		// logs
		logger = LogManager.getLogger(this.getClass());
		logger.debug("debugging.....");
		
		
	}
	
	
	@Test(priority=1)
	public void test_get_store_inventory()
	{
		Response response = StoreEndPoints.get_store_inventory();
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
	}
	
	
	
	@Test(priority=2)
	public void test_create_store_order_id()
	{
		logger.info("*******Create Store OrderID *********************");
		Response response = StoreEndPoints.create_store_order_id(storePayload);
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		logger.info("*******Successfuly Created Order id  *********************");
	}
	
	@Test(priority=3)
	public void test_get_order_id()
	{
		logger.info("*******Get Store OrderID *********************");
		Response response = StoreEndPoints.get_created_order_id(this.storePayload.getId());
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		logger.info("*******Successfuly Got Order id  *********************");
		
	}
	
	@Test(priority=4)
	public void test_delete_order_id()
	{
		logger.info("*******Delete Store OrderID *********************");
		Response response = StoreEndPoints.delete_store_order_id(this.storePayload.getId());
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		logger.info("*******Successfuly Got Deleted Order id  *********************");
	}
}
