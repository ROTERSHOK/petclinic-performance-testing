package ru.tbank.answer.simulations;

import io.gatling.javaapi.core.Simulation;

import static io.gatling.javaapi.core.CoreDsl.atOnceUsers;
import static ru.tbank.answer.Protocols.httpProtocolExample;
import static ru.tbank.answer.scenarios.HttpScenario.CheckGoldWarehouseStockScn;

public class DebugCheckGoldWarehouseStock extends Simulation {
    {
        setUp(
                CheckGoldWarehouseStockScn
                        .injectOpen(atOnceUsers(1)))
                .protocols(httpProtocolExample);
    }
}