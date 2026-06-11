package ru.tbank.answer.simulations;

import io.gatling.javaapi.core.Simulation;

import static io.gatling.javaapi.core.CoreDsl.*;
import static ru.tbank.answer.Protocols.httpProtocolExample;
import static ru.tbank.answer.scenarios.HttpScenario.CheckGoldWarehouseStockScn;

public class BenchmarkCheckGoldWarehouseStock extends Simulation {

    private static final int INTENSITY_IN_USERS = 30; // в нашем случае 1 юзер = 1 RPS
    private static final int RAMP_UP_TIME_IN_SECONDS = 60;
    private static final int STAGES_NUMBER = 3;
    private static final int STAGE_LENGTH_IN_SECONDS = 180;
    private static final int MAX_DURATION_TIME_PLUS_10_SECONDS = RAMP_UP_TIME_IN_SECONDS + STAGES_NUMBER * STAGE_LENGTH_IN_SECONDS + 10;

    {
        setUp(
                CheckGoldWarehouseStockScn
                        .injectOpen(
                                incrementUsersPerSec(INTENSITY_IN_USERS / STAGES_NUMBER)
                                        .times(STAGES_NUMBER)
                                        .eachLevelLasting(STAGE_LENGTH_IN_SECONDS)
                                        .separatedByRampsLasting(RAMP_UP_TIME_IN_SECONDS / STAGES_NUMBER)
                                        .startingFrom(0))
                        .protocols(httpProtocolExample))
                .maxDuration(MAX_DURATION_TIME_PLUS_10_SECONDS);
    }
}
