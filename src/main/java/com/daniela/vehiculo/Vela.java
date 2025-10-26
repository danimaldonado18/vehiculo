package com.daniela.vehiculo;

/*Autor: Daniela Maldonado
*Fecha y version: 26/10/2025 version 1.0
* Esta interfaz denominada vela modela una superficie utilizada para
* propulsar una embarcacion mediante la accion del viento sobre ella.
* la interfaz sera implementada por la clase Acuatico*/

public interface Vela {
    /*
    * Metodo abstracto que recomienda una determinada velocidad del vehiculo
    * de acuerdo a la velocidad del viento
    * @param velocidadViento parametro que define la velocidad del viento
    * que influenciara en la velocidad ectual del vehiculo*/

    void recomendarVelocidad(int velocidadViento);
}
