package Tests;

import Base.BaseTest;
import Endpoints.ApiEndPoints;
import Payload.UserPayload;
import Utils.Logs;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.Matchers.*;

public class UserTest extends BaseTest {

    @Test(description = "Create user",priority = 1)
    public void createUser()
    {
        UserPayload userPayload = new UserPayload(3,"username","esraa"
                ,"ali","test@test.com","p@ssw0rd","123456789",1);

        ApiEndPoints.createUser(requestSpec,userPayload)
                .then()
                .log().all()
                .statusCode(200)
                .body("message",equalTo("3"))
                .time(lessThan(3000l));
    }
    @Test(description = "Create list of users",priority = 2)
    public void createListOfUsers()
    {
        UserPayload userPayload = new UserPayload(7,"string","string"
                ,"string","string","string","string",0);

        List<UserPayload> usersList = new ArrayList<>();
        usersList.add(userPayload);

        ApiEndPoints.createListUsers(requestSpec,usersList)
                .then()
                .log().all()
                .statusCode(200)
                .body("message",equalTo("ok"))
                .time(lessThan(3000l));
        Logs.info("List Of Users Created");
    }

    @Test(description = "Get user by username",priority = 3)
    public void getUserByUserName()
    {
        ApiEndPoints.getUser(requestSpec,"username")
                .then()
                .log().all()
                .statusCode(200)
                .body("username",equalTo("username"))
                .time(lessThan(3000l));
        Logs.info("Get User By Username");
    }

    @Test(description = "Update user",priority = 4)
    public void updateUser()
    {
        UserPayload userPayload = new UserPayload(6,"username","esraa"
                ,"ali","test@test.com","p@ssw0rd","123456789",0);

        ApiEndPoints.updateUser(requestSpec,userPayload,"username")
                .then()
                .log().all()
                .statusCode(200)
                .body("message",equalTo("6"))
                .time(lessThan(3000l));
        Logs.info("User Updated");
    }

    @Test(description = "Delete user",priority = 5)
    public void deleteUser()
    {
        ApiEndPoints.deleteUser(requestSpec,"username")
                .then()
                .log().all()
                .statusCode(200)
                .body("message",equalTo("username"))
                .time(lessThan(3000l));
        Logs.info("User Deleted");
    }

    @Test(description = "Logs user into the system")
    public void logsUserIntoTheSystem()
    {
        ApiEndPoints.loginUser(requestSpec,"username","p@ssw0rd")
                .then()
                .log().all()
                .statusCode(200)
                .body(containsString("logged in user"))
                .time(lessThan(3000l));
        Logs.info("User Logged in Successfully");
    }

    @Test(description = "Logs out current logged in user session")
    public void logsOutCurrentLoggedInUserSession()
    {
        ApiEndPoints.logoutUser(requestSpec)
                .then()
                .log().all()
                .statusCode(200)
                .body("message",equalTo("ok"))
                .time(lessThan(3000l));
        Logs.info("User Logged out Successfully");
    }
}
