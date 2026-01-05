package Endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

public class ApiEndPoints {


    public static Response createPet(RequestSpecification requestSpec,Object payload)
    {
        return   given(requestSpec)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/pet");
    }

    public static Response updatePet(RequestSpecification requestSpec, Object payload)
    {
        return given(requestSpec)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .put("/pet");
    }

    public static Response findPetByStatus(RequestSpecification requestSpec, String status)
    {
        return given(requestSpec)
                .queryParam("status",status)
                .when()
                .get("/pet/findByStatus");
    }

    public static Response findPetByID(RequestSpecification requestSpec, int petID)
    {
        return given(requestSpec)
                .pathParam("petID",petID)
                .when()
                .get("/pet/{petID}");
    }

    public static Response deletePet(RequestSpecification requestSpec, int petID)
    {
        return given(requestSpec)
                .pathParam("petID",petID)
                .when()
                .delete("/pet/{petID}");
    }

    public static Response findPetInventoriesByStatus(RequestSpecification requestSpec)
    {
       return given(requestSpec)
               .when()
               .get("/store/inventory");
    }

    public static Response createOrder(RequestSpecification requestSpec, Object payload)
    {
        return given(requestSpec)
        .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/store/order");
    }

    public static Response findOrderByID(RequestSpecification requestSpec, int orderID)
    {
        return given(requestSpec)
                .pathParam("orderID",orderID)
                .when()
                .get("/store/order/{orderID}");
    }

    public static Response deleteOrderByID(RequestSpecification requestSpec, int orderID)
    {
        return given(requestSpec)
                .pathParam("orderID",orderID)
                .when()
                .delete("/store/order/{orderID}");
    }

    public static Response createUser(RequestSpecification requestSpec, Object payload)
    {
        return given(requestSpec)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/user");
    }

    public static Response createListUsers(RequestSpecification requestSpec, Object payload)
    {
        return given(requestSpec)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/user/createWithList");
    }

    public static Response getUser(RequestSpecification requestSpec,String userName)
    {
        return given(requestSpec)
                .pathParam("userName",userName)
                .when()
                .get("/user/{userName}");
    }

    public static Response updateUser(RequestSpecification requestSpec,Object payload,String userName)
    {
        return given(requestSpec)
                .contentType(ContentType.JSON)
                .body(payload)
                .pathParam("userName",userName)
                .when()
                .put("/user/{userName}");
    }

    public static Response deleteUser(RequestSpecification requestSpec,String userName)
    {
        return given(requestSpec)
                .pathParam("userName",userName)
                .when()
                .delete("/user/{userName}");
    }

    public static Response loginUser(RequestSpecification requestSpec,String userName, String password)
    {
        return given(requestSpec)
                .queryParam("userName",userName)
                .queryParam("password",password)
                .when()
                .get("/user/login");
    }

    public static Response logoutUser(RequestSpecification requestSpec)
    {
        return given(requestSpec)
                .when()
                .get("/user/logout");
    }






}
