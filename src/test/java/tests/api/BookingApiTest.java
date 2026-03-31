package tests.api;

import api.BookerClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.JsonDataReader;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class BookingApiTest {

    private BookerClient client;
    private String token;

    @BeforeClass
    public void setup() {
        client = new BookerClient();
        token = client.createToken("admin", "password123")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

    @DataProvider(name = "apiBookings")
    public Iterator<Object[]> apiBookings() {
        List<Map<String, Object>> bookings = JsonDataReader.readList("testdata/api-bookings.json");
        return bookings.stream().map(record -> new Object[]{record}).iterator();
    }

    @Test(dataProvider = "apiBookings")
    public void positiveCreate(Map<String, Object> booking) {
        client.createBooking(booking)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/create-booking-schema.json"));
    }

    @Test
    public void negativeMalformed() {
        Response response = client.createBookingRaw("{bad json");
        Assert.assertTrue(response.statusCode() >= 400);
    }

    @Test
    public void boundaryZeroPrice() {
        Map<String, Object> booking = JsonDataReader.readObject("testdata/api-boundary-booking.json");

        client.createBooking(booking)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/create-booking-schema.json"));
    }
}
