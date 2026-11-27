package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.controller.Simulation;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.InputConsole;
import com.akvamarinika.simulation.view.Renderer;
import com.akvamarinika.simulation.view.RendererConsole;
import com.akvamarinika.simulation.view.UserInput;

import java.util.List;

public class SimulationFactory {
    private static final int FIELD_HEIGHT = 10;
    private static final int FIELD_WIDTH = 10;

    public Simulation create(){
        SimulationContext context = createSimulationContext();
        return new Simulation(context);
    }

    private SimulationContext createSimulationContext(){
        Field field = createField();
        UserInput userInput = new InputConsole();
        Renderer renderer = createRenderer();
        EntityFactory entityFactory = createEntityFactory();
        EntitySpawn entitySpawn = createEntitySpawn(field, entityFactory);

        ActionFactory actionFactory = createActionFactory();
        List<Action> initActions = actionFactory.createInitActions(entitySpawn);
        List<Action> turnActions = actionFactory.createTurnActions(field, entitySpawn);

        return SimulationContext.builder()
                .field(field)
                .inputConsole(userInput)
                .renderer(renderer)
                .initActions(initActions)
                .turnActions(turnActions)
                .build();
    }

    private ActionFactory createActionFactory() {
        return new ActionFactory();
    }

    private Field createField() {
        return new Field(FIELD_HEIGHT, FIELD_WIDTH);
    }

    private EntityFactory createEntityFactory() {
        return new EntityFactory();
    }

    private EntitySpawn createEntitySpawn(Field field, EntityFactory entityFactory) {
        return new EntitySpawn(field, entityFactory);
    }

    private Renderer createRenderer() {
        return new RendererConsole();
    }
}
