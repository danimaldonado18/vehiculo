package com.daniela.vehiculo;

/*Autor : Daniela Maldonado
*Fecha y version: 26/10/2025 version 1.0
* clase abstracta es una clase que no puede ser instanciada directamente,
* es decir no se pueden crear objetos a partir de ella. Su principal
* proposito es servir como modelo o plantilla para que otras clases
* hereden sus caracteristicas.
* Las clases abstractas se utilizan cuando se quiere definir un
* comportamiento comun para un conjunto de clases relacinadas, pero dejando ciertos detalles
* sin implementar, para que las aub clases los definan segun sus propias necesidades*/

public  abstract class Vehiculo {
    int velocidadActual;
    int velocidadMaxima;
    public Vehiculo(int velocidadActual, int velocidadMaxima){
        this.velocidadActual=velocidadActual;
        this.velocidadMaxima=velocidadMaxima;
    }
    public void imprimir(){
        System.out.println("Velocida actual: "+ velocidadActual);
        System.out.println("Velocidad maxima: "+ velocidadMaxima);
    }
    /*
    * Metodo abstracto que permite incrementar la velocidad de un vehiculo
    * @param velocidad parametro que define el incremento de la velocidad
    * de un vehiculo
    *
    * Un metodo abstracto es aquel que se declara pero no se implementa dentro
    * de una clase abstracta. Su cuerpo es reemplazado por una declaracion
    * vacia, y las clases hijas (subclases) son las responsables
    * de proporcionar la implementacion concreta del metodo*/
    abstract void acelerar(int velocidad);
    /*
    * Metodo abstracto que permite decrementar la velocidad de un vehiculo
    * @param valocidad parametro que define el decremento de la velocidad
    * de un vehiculo*/
    abstract void frenar(int velocidad);

}
