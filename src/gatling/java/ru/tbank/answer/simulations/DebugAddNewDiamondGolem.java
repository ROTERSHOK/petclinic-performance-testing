package ru.tbank.answer.simulations;

import io.gatling.javaapi.core.Simulation;

import static io.gatling.javaapi.core.CoreDsl.atOnceUsers;
import static ru.tbank.answer.Protocols.httpProtocolExample;
import static ru.tbank.answer.scenarios.HttpScenario.*;

public class DebugAddNewDiamondGolem extends Simulation {
    {
        setUp(
                AddNewDiamondGolemScn
                        .injectOpen(atOnceUsers(1)))
                .protocols(httpProtocolExample);
    }
}