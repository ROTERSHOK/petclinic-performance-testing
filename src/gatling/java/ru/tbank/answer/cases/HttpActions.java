package ru.tbank.answer.cases;

import io.gatling.javaapi.http.HttpRequestActionBuilder;

import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class HttpActions {

    public static HttpRequestActionBuilder checkGoldWarehouseStock = http("GET /warehouses/1 [Gold]")
            .get("/warehouses/1")
            .check(status().is(200));

    public static HttpRequestActionBuilder checkDiamondWarehouseStock = http("GET /warehouses/2 [Diamond]")
            .get("/warehouses/2")
            .check(status().is(200));

    public static HttpRequestActionBuilder addNewDiamondGolem = http("POST /warehouses/2/golems/new [Diamond]")
            .post("/warehouses/2/golems/new")
            .formParam("id", "")
            .formParam("name", "golem-#{randomName}")
            .formParam("type", "Diamond")
            .formParam("size", "huge")
            .check(status().is(302));
}
