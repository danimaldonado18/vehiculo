package com.daniela.vehiculo;

/*
* Autor Daniela Maldonado
* fecha y version: 26/10/2025 version 1.0
* la clase terrestre con extencion de la clase Vehiculos e implementado la interfaz Motor
* */
public class Terrestre extends Vehiculo implements Motor{
    /*El constructor de la clase Terrestre
    * @param velocidadActual parametro ue define la velocidad actual de un vehiculo terrestre
    * @param velocidadMaxima parametro que define la velocidad maxima oermitida para
    * un vehiculo terrestre*/
    public Terrestre(int velocidadActual, int velocidadMaxima){
        //invoca al constructor de la clase padre
        super(velocidadActual, velocidadMaxima);
    }
    /*
    * implemntacion del metodo abstracto acelerar heredado de un vehiculo que permite
    * incrementar la velocidad de un vehiculo terrestre
    * @param velocidad perametro que define el incremento de la velocidad de un
    * vehiculo terrestre*/
    public void acelerar(int velocidad){
        int vel = velocidadActual+velocidad;
        if (vel>velocidadMaxima) {
            System.out.println("Supera la velocidad maxima permitida");
        }else{
            velocidadActual=vel;
        }
    }
    /*
    * Implementacion del metodo abstracto frenar heredado de vehiculo que permite
    * decrementar la velocidad de un vehiculo terrestre
    * @param velocidad parametro que define el decremento de la velocidad
    * de un vehiculo terrestre*/
    public void frenar(int velocidad){
        int vel=velocidadActual-velocidad;
        if (vel<0) {
            System.out.println("La velocidad no puede ser negativa");
        }else{
            velocidadActual=vel;

        }
    }
    /*
    * Implementacion del metodo abstracto calcularRevolucionesMotor
    * heredado de vehiculo que calcula las revoluciones de un motor
    * como la multiplicacion de su fuerza por su radio
    * @param fuerza parametro que define la fuerza del motor de un vehiculo
    * @param radio parametro que define el radio del motor e u vehiculo*/
    public int calcularRevolucionMotor(int fuerza, int radio){
        return (fuerza*radio);
    }
}
