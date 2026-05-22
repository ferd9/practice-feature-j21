package org.example.recordpattern;

public class LogicExecution {

    public static double calcularArea(Figura f){
        if(f instanceof Rectangulo r){
            return r.ancho() * r.alto();
        }else if(f instanceof Cuadrado c){
            return c.lado() * c.lado();
        }else if(f instanceof Triangulo t){
            return t.base() * t.altura() / 2;
        }else{
            throw new IllegalArgumentException("Figura no valida");
        }

    }

    public static double calcularAreaInferido(Figura f){
        if(f instanceof Rectangulo(var ancho, var alto)){
            return ancho * alto;
        }else if(f instanceof Cuadrado(var lado)){
            return lado * lado;
        }else if(f instanceof Triangulo(var base, var altura)){
            return base * altura / 2;
        }else{
            throw new IllegalArgumentException("Figura no valida");
        }
    }

    public static double calcularAreaMejorado(Figura f){
        return switch (f) {
            case Rectangulo(var ancho, var alto) -> ancho * alto;
            case Cuadrado(var lado) -> lado * lado;
            case Triangulo(var base, var altura) -> base * altura / 2;
            case null, default -> throw new IllegalArgumentException("Figura no valida");
        };
    }

    public static double calcularAreaSealedInterface(Figura f){
        return switch (f) {
            case Rectangulo(var ancho, var alto) -> ancho * alto;
            case Cuadrado(var lado) -> lado * lado;
            case Triangulo(var base, var altura) -> base * altura / 2;
            //case Circulo(Punto(_, _), var radio) -> Math.PI * radio * radio; //Punto(_, _) soportado solo en java 22
            case null, default -> throw new IllegalArgumentException("Figura no valida");
        };
    }
}
