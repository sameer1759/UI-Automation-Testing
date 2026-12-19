package Test;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

public class APItestingPractice {
    @Test
    public void apiTest()
    {
        HashMap<Object,Object> LoginPayload = new HashMap<>();
        LoginPayload.put("email","sameerdukare07@gmail.com");
        LoginPayload.put("password","Sameerbaby07@");

        Playwright playwright= Playwright.create();
        APIRequestContext apirequest = playwright.request().newContext();
        APIResponse loginResponse = apirequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login",
                RequestOptions.create().setData(LoginPayload));
        Assert.assertTrue(loginResponse.ok());
        System.out.println(loginResponse.text());

        String token = JsonPath.read(loginResponse.text(),"$.token");
        System.out.println("Login success "+token);

        // GET WEEKND EVENT
        APIResponse getEventResponse = apirequest.get("https://api.eventhub.rahulshettyacademy.com/api/events/31292",
                RequestOptions.create().setHeader("authorization", "Bearer "+token));
        Assert.assertTrue(loginResponse.ok());
        System.out.println(loginResponse.text());

        //BOOKINGS
        HashMap<Object,Object> BookingPayload = new HashMap<>();
        BookingPayload.put("customerName","Sameer Dukare");
        BookingPayload.put("customerEmail","sameerdukare07@gmail.com");
        BookingPayload.put("customerPhone","8080981759");
        BookingPayload.put("quantity",1);
        BookingPayload.put("eventId",31292);

        APIResponse bookingResponse = apirequest.post("https://api.eventhub.rahulshettyacademy.com/api/bookings",
                RequestOptions.create().setData(BookingPayload).setHeader("authorization", "Bearer "+token));
        Assert.assertTrue(bookingResponse.ok());
        int bookingId = JsonPath.read(bookingResponse.text(),"$.data.id");
        System.out.println(bookingId);

        //DELETE BOOKINGS
        APIResponse deleteBookingResponse = apirequest.delete("https://api.eventhub.rahulshettyacademy.com/api/bookings/"+ bookingId,
        RequestOptions.create().setHeader("authorization", "Bearer "+token));
        Assert.assertTrue(deleteBookingResponse.ok());
        System.out.println(deleteBookingResponse.text());

        //VERIFIACTION OF DELETION
        APIResponse afterdeleteBookingResponse = apirequest.get("https://api.eventhub.rahulshettyacademy.com/api/bookings/",
        RequestOptions.create().setHeader("authorization", "Bearer "+token));
        List<Integer> bookingIdsAfterDeletion = JsonPath.read(afterdeleteBookingResponse.text(),"$.data[*].id");
        Assert.assertFalse(bookingIdsAfterDeletion.contains(bookingId));
        System.out.println(bookingIdsAfterDeletion);


    }
}
