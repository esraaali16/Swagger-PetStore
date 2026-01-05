package Tests;

import Base.BaseTest;

import Endpoints.ApiEndPoints;
import Payload.StorePayload;
import Utils.Logs;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;


public class StoreTests extends BaseTest {

    @Test(description = "Get pet inventories by status",priority = 1)
    public void getPetInventoriesByStatus()
    {
        ApiEndPoints.findPetInventoriesByStatus(requestSpec)
                .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(3000l));
        Logs.info("Get Pet inventories By Status");
    }

    @Test(description = "Create order",priority = 2)
    public void placeAnOrderForAPet()
    {
        StorePayload storePayload = new StorePayload(10,20,1,
                "2025-12-23T18:55:48.217Z","placed",true);

        ApiEndPoints.createOrder(requestSpec,storePayload)
                .then()
                .log().all()
                .statusCode(200)
                .body("id",equalTo(10))
                .time(lessThan(3000l));
        Logs.info("Order Created");
    }

    @Test(description = "Get order by Id",dependsOnMethods = {"placeAnOrderForAPet"})
    public void getOrderById()
    {
        ApiEndPoints.findOrderByID(requestSpec,10)
                .then()
                .log().all()
                .statusCode(200)
                .body("id",equalTo(10))
                .time(lessThan(3000l));
        Logs.info("Get Order By ID");
    }

    @Test(description = "Delete order by ID",priority = 3)
    public void deleteOrderById()
    {
        ApiEndPoints.deleteOrderByID(requestSpec,10)
                .then()
                .log().all()
                .statusCode(200)
                .body("message",equalTo("10"))
                .time(lessThan(3000l));
        Logs.info("Order Deleted");
    }
}
