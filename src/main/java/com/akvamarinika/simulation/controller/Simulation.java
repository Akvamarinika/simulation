package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.factory.EntityFactory;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.entity.Grass;
import com.akvamarinika.simulation.model.entity.Herbivore;
import com.akvamarinika.simulation.model.entity.Rock;
import com.akvamarinika.simulation.model.entity.Tree;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.Renderer;

import java.util.ArrayList;
import java.util.List;

public class Simulation {
    private final List<Action> initActions = new ArrayList<>();
    private final Field field;
    private final Renderer renderer;

    public Simulation(Field field, Renderer renderer) {
        this.field = field;
        this.renderer = renderer;
    }

    public void start(){
        init();
        try {
            while (true) {
                renderer.displayField(field);
                Action action = new CreatureMovementAction(field);
                action.execute();
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void init() {
        EntityFactory entityFactory = new EntityFactory();
        initActions.add(new SpawnAction(field, entityFactory, new SpawnTask(Herbivore.class, 1)));
        initActions.add(new SpawnAction(field, entityFactory, new SpawnTask(Grass.class, 1)));
        initActions.add(new SpawnAction(field, entityFactory, new SpawnTask(Rock.class, 5)));
        initActions.add(new SpawnAction(field, entityFactory, new SpawnTask(Tree.class, 5)));

        for (Action action : initActions){
            action.execute();
        }
    }
}
