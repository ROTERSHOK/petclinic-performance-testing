package ru.tbank.answer.simulations;

import io.gatling.javaapi.core.Simulation;

import static io.gatling.javaapi.core.CoreDsl.*;
import static ru.tbank.answer.Protocols.httpProtocolExample;
import static ru.tbank.answer.scenarios.HttpScenario.CheckBothWarehousesStockAndAddNewDiamondGolemsScn;

public class StabilityCheckBothWarehousesStockAndAddNewDiamondGolems extends Simulation {

    private static final int INTENSITY_IN_USERS = 30;
    private static final int RAMP_UP_TIME_IN_SECONDS = 60;
    private static final int STAGE_LENGTH_IN_SECONDS = 600;
    private static final int MAX_DURATION_TIME_PLUS_10_SECONDS = RAMP_UP_TIME_IN_SECONDS + STAGE_LENGTH_IN_SECONDS + 10;

    {
        setUp(
                CheckBothWarehousesStockAndAddNewDiamondGolemsScn
                        .injectOpen(rampUsersPerSec(0)
                                        .to(INTENSITY_IN_USERS)
                                        .during(RAMP_UP_TIME_IN_SECONDS),
                                constantUsersPerSec(INTENSITY_IN_USERS)
                                        .during(STAGE_LENGTH_IN_SECONDS))
                        .protocols(httpProtocolExample))
                .maxDuration(MAX_DURATION_TIME_PLUS_10_SECONDS);
    }
}
