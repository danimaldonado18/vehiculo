package com.daniela.vehiculo;

/* Autor Daniela Maldonado
*Fecha y version: 26/10/2025 version 1.0
* Esta interfaz denomina motor modela un motor que sera implementado por las clases terrestres
* y acuatico*/

public interface Motor {
    /*
    * Metodo abstracto que permite calcular las revoluciones de un motor a partir de la
    * fuerza y radio del motor
    * @param fuerza parametro que define la fuerza del motor de un vehiculo
    * @param redio parametro que define el radio del motor de un vehiculo*/
    int calcularRevolucionMotor(int fuerza, int radio);
}
