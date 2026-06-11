package ru.tbank;

import io.gatling.app.Gatling;
import io.gatling.core.config.GatlingPropertiesBuilder;
import ru.tbank.answer.simulations.DebugCheckGoldWarehouseStock;

public class GatlingRunner {

    public static void main(final String[] args) {
        GatlingPropertiesBuilder props = new GatlingPropertiesBuilder()
                .simulationClass(DebugCheckGoldWarehouseStock.class.getName()); // выбор симуляции для локального запуска теста

        Gatling.fromMap(props.build());
    }
}
