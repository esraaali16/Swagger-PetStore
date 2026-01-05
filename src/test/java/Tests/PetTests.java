package Tests;

import Base.BaseTest;
import Endpoints.ApiEndPoints;
import Payload.CategoryPojo;
import Payload.PetPayload;
import Payload.TagsPojo;
import Utils.Logs;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.List;

public class PetTests extends BaseTest {

    @Test(description = "Create pet",priority = 1)
    public void createPetTest()
    {
        CategoryPojo categoryPojo = new CategoryPojo(1,"string");

       List<String> photoUrls = new ArrayList<>();
        photoUrls.add("string");

        TagsPojo tagsPojo = new TagsPojo(0,"string");


        List<TagsPojo> tagsList = new ArrayList<>();
        tagsList.add(tagsPojo);

        PetPayload petPayload = new PetPayload(5,categoryPojo,"string",photoUrls,tagsList,"available");

        ApiEndPoints.createPet(requestSpec,petPayload)
                    .then()
                    .log().all()
                    .statusCode(200)
                    .body("id",equalTo(5))
                    .time(lessThan(3000l));
        Logs.info("Pet Created");
    }

    @Test(description = "Update an existing pet",priority = 2)
    public void updateAnExistingPetTest()
    {

        CategoryPojo categoryPojo = new CategoryPojo(1,"string");

        List<String> photoUrls = new ArrayList<>();
        photoUrls.add("string");

        TagsPojo tagsPojo = new TagsPojo(0,"string");


        List<TagsPojo> tagsList = new ArrayList<>();
        tagsList.add(tagsPojo);

        PetPayload petPayload = new PetPayload(7,categoryPojo,"string",photoUrls,tagsList,"available");

        ApiEndPoints.updatePet(requestSpec,petPayload)
                .then()
                .log().all()
                .statusCode(200)
                .body("id",equalTo(7))
                .time(lessThan(3000l));
        Logs.info("An Existing Pet Updated");
    }

    @Test(description = "Find pet By status",dependsOnMethods = {"createPetTest"})
    public void findPetByStatusTest()
    {
        ApiEndPoints.findPetByStatus(requestSpec,"available")
                .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(3000l));
        Logs.info("Get Pet By Status");
    }

    @Test(description = "Find pet by ID",dependsOnMethods = {"createPetTest"})
    public void findPetByIDTest()
    {
        ApiEndPoints.findPetByID(requestSpec,5)
                .then()
                .log().all()
                .statusCode(200)
                .body("id",equalTo(5))
                .time(lessThan(3000l));
        Logs.info("Get Pet By ID");
    }

    @Test(description = "Delete pet",priority = 3)
    public void deletePet()
    {
        ApiEndPoints.deletePet(requestSpec,5)
                .then()
                .log().all()
                .statusCode(200)
                .body("message",equalTo("5"))
                .time(lessThan(3000l));
        Logs.info("Pet Deleted");
    }
}
