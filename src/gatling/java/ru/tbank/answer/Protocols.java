package ru.tbank.answer;

import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.http.HttpDsl.http;

public class Protocols {

    public static HttpProtocolBuilder httpProtocolExample =
            http.baseUrl("http://localhost:8080")
                .acceptHeader("*/*")
                .disableFollowRedirect();


}
