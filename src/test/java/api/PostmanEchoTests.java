package api;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostmanEchoTests {

    static {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    // ---------------- GET ----------------
    @Test
    public void getRequestTest() {

        given()
                .when()
                .get("/get?foo1=bar1&foo2=bar2")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", notNullValue());
    }

    // ---------------- POST ----------------
    @Test
    public void postRequestTest() {

        given()
                .contentType("application/json")
                .body("{\"name\":\"Ivan\",\"age\":25}")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("json.name", equalTo("Ivan"))
                .body("json.age", equalTo(25));
    }

    // ---------------- PUT ----------------
    @Test
    public void putRequestTest() {

        given()
                .contentType("application/json")
                .body("{\"status\":\"updated\"}")
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("json.status", equalTo("updated"))
                .body("url", containsString("/put"));
    }

    // ---------------- PATCH ----------------
    @Test
    public void patchRequestTest() {

        given()
                .contentType("application/json")
                .body("{\"field\":\"patched\"}")
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("json.field", equalTo("patched"));
    }

    // ---------------- DELETE ----------------
    @Test
    public void deleteRequestTest() {

        given()
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("url", containsString("/delete"));
    }
}