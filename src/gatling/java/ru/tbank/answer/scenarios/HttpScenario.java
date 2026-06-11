package ru.tbank.answer.scenarios;

import io.gatling.javaapi.core.ScenarioBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static ru.tbank.answer.cases.HttpActions.*;
import static ru.tbank.answer.feeders.Feeders.randomNameFeeder;

public class HttpScenario {

    public static ScenarioBuilder CheckGoldWarehouseStockScn = scenario("HTTP: CheckGoldWarehouseStockScn")
            .exec(checkGoldWarehouseStock);

    public static ScenarioBuilder CheckDiamondWarehouseStockScn = scenario("HTTP: CheckDiamondWarehouseStockScn")
            .exec(checkDiamondWarehouseStock);

    public static ScenarioBuilder AddNewDiamondGolemScn = scenario("HTTP: AddNewDiamondGolemScn")
            .feed(randomNameFeeder)
            .exec(addNewDiamondGolem);

    public static ScenarioBuilder CheckBothWarehousesStockAndAddNewDiamondGolemsScn = scenario("HTTP: CheckBothWarehousesStockAndAddNewDiamondGolemsScn")
            .randomSwitch().on(
                    percent(40.0).then(
                            exec(checkGoldWarehouseStock)),
                    percent(30.0).then(
                            exec(checkDiamondWarehouseStock)),
                    percent(30.0).then(
                            feed(randomNameFeeder)
                                    .exec(addNewDiamondGolem))
            );
}
