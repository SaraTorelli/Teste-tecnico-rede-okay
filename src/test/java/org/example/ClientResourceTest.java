package org.example;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

// Teste simples para verificar endpoint
@QuarkusTest
public class ClientResourceTest {

    @Test
    public void testListClientsEndpoint() {
        given()
          .when().get("/clients")
          .then()
             .statusCode(200);
    }
}
