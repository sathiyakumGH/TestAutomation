package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

public class BookerClient {

    private static final String BASE_URI = "https://restful-booker.herokuapp.com";

    public BookerClient() {
        RestAssured.baseURI = BASE_URI;
    }

    public Response createToken(String username, String password) {
        return RestAssured.given()
                .contentType("application/json")
                .body(Map.of("username", username, "password", password))
                .post("/auth");
    }

    public Response createBooking(Map<String, Object> body) {
        return RestAssured.given()
                .contentType("application/json")
                .body(body)
                .post("/booking");
    }

    public Response createBookingRaw(String body) {
        return RestAssured.given()
                .contentType("application/json")
                .body(body)
                .post("/booking");
    }

    public Response getBooking(int id) {
        return RestAssured.get("/booking/" + id);
    }

    public Response deleteBooking(int id, String token) {
        return RestAssured.given()
                .cookie("token", token)
                .delete("/booking/" + id);
    }

    public Response deleteBookingWithoutAuth(int id) {
        return RestAssured.delete("/booking/" + id);
    }
}
