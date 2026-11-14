package com.akvamarinika.simulation.model.action;

import java.util.Scanner;

public class InputConsole {
    private final Scanner scanner = new Scanner(System.in);

    public String readSymbol(){
        String symbol = scanner.nextLine();
        return symbol;
    }
}
