package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.model.action.Action;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.Renderer;
import com.akvamarinika.simulation.view.UserInput;

import java.util.List;

public record SimulationContext(
        Field field,
        UserInput userInput,
        Renderer renderer,
        List<Action> initActions,
        List<Action> turnActions
) {
    public static Builder builder(){
        return new Builder();
    }

    public static class Builder {
       private Field field;
       private UserInput userInput;
       private Renderer renderer;
       private List<Action> initActions;
       private List<Action> turnActions;

        public Builder field(Field field) {
            this.field = field;
            return this;
        }

        public Builder inputConsole(UserInput userInput) {
            this.userInput = userInput;
            return this;
        }

        public Builder renderer(Renderer renderer) {
            this.renderer = renderer;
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
            return new SimulationContext(field, userInput, renderer, initActions, turnActions);
        }
    }
}
