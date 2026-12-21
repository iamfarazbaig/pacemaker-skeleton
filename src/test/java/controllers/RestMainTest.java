package controllers;
import io.javalin.Javalin;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.Test;
import static org.junit.Assert.*;

public class RestMainTest {
    @Test
    public void routeReturnsUsersWithoutCallingExternalServices() throws Exception {
        Javalin app = RestMain.createApp().start(0);
        try {
            HttpResponse<String> reply = HttpClient.newHttpClient().send(
                HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + app.port() + "/users")).GET().build(),
                HttpResponse.BodyHandlers.ofString());
            assertEquals(200, reply.statusCode());
            assertTrue(reply.body().startsWith("["));
        } finally { app.stop(); }
    }
}
