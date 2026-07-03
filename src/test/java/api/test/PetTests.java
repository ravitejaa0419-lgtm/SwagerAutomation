package api.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import java.util.List;
import api.endpoints.PetEndPoints;
import api.payload.Pet;
import io.restassured.response.Response;

public class PetTests {

	Faker faker;
	Pet petPayload;
	public Logger logger;
	
	@BeforeClass
	public void setup()
	{
		faker = new Faker();
		petPayload = new Pet();
		
		// ===== Pet main fields =====
	    petPayload.setId(faker.number().numberBetween(1000, 9999));
	    petPayload.setName(faker.animal().name());
	    petPayload.setStatus("available");
	    
	    // ===== Category object =====
	    
	    Pet.Category category = new Pet.Category();
	    category.setId(faker.number().numberBetween(1, 100));
	    category.setName("Dogs");
	    
	    petPayload.setCategory(category);
	    
	    // ===== Tag object =====
	    Pet.Tag tag = new Pet.Tag();
	    tag.setId(faker.number().numberBetween(1, 100));
	    tag.setName("pet-tag");

	    petPayload.setTags(List.of(tag));
	    
	    // ===== Photo URL =====
	    petPayload.setPhotoUrls(List.of("https://example.com/dog.jpg"));
	    
	    
		
		// logs
		logger = LogManager.getLogger(this.getClass());
		logger.debug("debugging.....");
		
		
	}
	
	@Test(priority=1)
	public void test_create_pet()
	{
		Response response = PetEndPoints.create_pet(petPayload);
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		
	}
	
	
	@Test(priority=2)
	public void test_upload_photo()
	{
		Response response = PetEndPoints.upload_photo_pet(this.petPayload.getId());
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=3)
	public void test_update_pet()
	{
		Pet updatePayload= new Pet();
		
		// IMPORTANT: KEEP SAME ID
	    updatePayload.setId(petPayload.getId());

	    // update fields
	    updatePayload.setName("UpdatedDoggie");

	    Pet.Tag tag = new Pet.Tag();
	    tag.setId(999);
	    tag.setName("updated-tag");

	    updatePayload.setTags(List.of(tag));

	    petPayload.setTags(List.of(tag));
		Response response = PetEndPoints.update_pet(updatePayload);
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
	}
	
	
	
	@Test(priority=4)
	public void test_update_by_petid()
	{
		String name = "tommy";
	    String status = "placed";
		Response response = PetEndPoints.update_petbyid(this.petPayload.getId(),name,status);
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=5)
	public void test_get_by_petid()
	{
		Response response = PetEndPoints.get_by_petid(this.petPayload.getId());
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=6)
	public void test_get_findbyStatus()
	{
		Response response = PetEndPoints.get_findbyStatus();
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=7)
	public void test_delete_by_petid()
	{
		Response response = PetEndPoints.delete_petbyid(this.petPayload.getId());
		response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
	}
	
}
