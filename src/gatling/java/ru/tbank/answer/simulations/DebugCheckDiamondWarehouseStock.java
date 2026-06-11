package ru.tbank.answer.simulations;

import io.gatling.javaapi.core.Simulation;

import static io.gatling.javaapi.core.CoreDsl.atOnceUsers;
import static ru.tbank.answer.Protocols.httpProtocolExample;
import static ru.tbank.answer.scenarios.HttpScenario.*;

public class DebugCheckDiamondWarehouseStock extends Simulation {
    {
        setUp(
                CheckDiamondWarehouseStockScn
                        .injectOpen(atOnceUsers(1)))
                .protocols(httpProtocolExample);
    }
}