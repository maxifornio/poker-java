/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaPoker;

/**
 *
 * @author camac
 */
public enum Situacion {
    ACCION_PENDIENTE, //Aun no aposto ni pago una apuesta
    APUESTA_INICIADA,
    PASO,
    APUESTA_PAGADA,
    PIDIO_CARTAS,
    NO_PAGO_LA_APUESTA,
    NO_INICIO_APUESTA; //Paso y esta fuera de la mano
}
