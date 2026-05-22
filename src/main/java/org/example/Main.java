package org.example;

import org.example.recordpattern.*;

import static org.example.recordpattern.LogicExecution.calcularArea;
import static org.example.recordpattern.LogicExecution.calcularAreaSealedInterface;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Rectangulo rectangulo = new Rectangulo(15.0,63.0);
        System.out.println(calcularAreaSealedInterface(rectangulo));
    }


}