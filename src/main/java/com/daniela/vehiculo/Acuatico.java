package com.daniela.vehiculo;

/*
* Autor: Daniela Maldonado
* Fecha y version: 26/10/2015 version 1.0
* La clase Acuatico con extension de vehiculo e implementando las interfaces Motor y Vela
* */
public class Acuatico extends Vehiculo implements Motor, Vela{
    /*
     * Construstor de la clase Acuatico
     * @param velocidadActual parametro que define la velocidad actual
     * de un vehiculo acuatico
     * @param velocidadMaxima parametro que define la velocidad
     * maxima permitida para un vehiculo acuatico
     *
     * */
    public Acuatico(int velocidadActual, int velocidadMaxima){
        //invocamos al constructor de la clase padre
        super(velocidadActual, velocidadMaxima);

    }
    /*
    * Implementacion del metodo abstracto acelerar heredado de
    * Vehiculo que permite incrementar la velocidad de un vehiculo
    * acuatico
    * @param velocidad parametro que define el incremento de +velocidad
    * de un vehiculo acuatico*/
    void acelerar(int velocidad){
        int vel= velocidadActual + velocidad;
        if (vel>velocidadMaxima) {
            System.out.println("Supera la velocidad maxima permitida");
        }else{
            velocidadActual=vel;
        }
    }
    /*
    * Implementacion del metodo abstracto frenar heredado de vehiculo
    * wue permite decrementar la velocidad de un vehiculo acuatico
    * @param velocidad para,etro que define el decremento de
    * velocidad de un vehiculo acuatico
    * */
    void frenar(int velocidad){
        int vel= velocidadActual- velocidad;
        if (vel < 0) {
            System.out.println("La velocidad no puede ser negativa");
        }else{
            velocidadActual= vel;
        }
    }
    /*
    * Implementacion del metodo abstracto calcularRevolucionMotor
    * heredado de vehiculo que calcula las revoluciones de un motor como
    * la multiplicacion de su fuerza por su radio
    * @param fuerza parametro que define la fuerza qu tiene el motor
    * de un vehiculo acuatico
    * @param radio parametro que define el radio de un motor de un vehiculo acuatico*/

    public int calcularRevolucionMotor(int fuerza, int radio){
        return (fuerza * radio);
    }
    /*
    * Implementacion de metodo abstracto recomendarVelocidad
    * proveniente de la interfaz Vela que recomienda una determinada
    * velocidad del vehiculo de acuerdo a la velocidad del viento
    * @param velocidaViento parametro que define la velocidad del viento que influenciara
    * la velocidad actual del vehiculo*/

    public void recomendarVelocidad(int velocidadViento){
        if (velocidadViento > 80 || velocidadViento < 10){
            velocidadActual =0;
        }
    }
}
