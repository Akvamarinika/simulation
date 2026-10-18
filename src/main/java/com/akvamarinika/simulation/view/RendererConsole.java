package com.akvamarinika.simulation.view;

public class RendererConsole implements Renderer {
    private static final String PLACEHOLDER_FIELD = "*  ";
    public void displayField(int height, int width) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(PLACEHOLDER_FIELD);
            }
            System.out.println();
        }
    }
}
