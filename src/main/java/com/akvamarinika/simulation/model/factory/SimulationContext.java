package com.akvamarinika.simulation.model.factory;

import com.akvamarinika.simulation.model.action.Action;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;

public record SimulationContext(
        Field field,
        List<Action> initActions,
        List<Action> turnActions
) {
    public static Builder builder(){
        return new Builder();
    }

    public static class Builder {
       private Field field;
       private List<Action> initActions;
       private List<Action> turnActions;

        public Builder field(Field field) {
            this.field = field;
            return this;
        }

        public Builder initActions(List<Action> initActions) {
            this.initActions = initActions;
            return this;
        }

        public Builder turnActions(List<Action> turnActions) {
            this.turnActions = turnActions;
            return this;
        }

        public SimulationContext build(){
            return new SimulationContext(field, initActions, turnActions);
        }
    }
}
