/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Fachada;

import Exceptions.PokerException;
import StateEstadoMesa.MesaDeJuego;
import LogicaPoker.*;
import PolimorfismoFigura.*;
import java.util.ArrayList;

/**
 *
 * @author camac
 */
public class ControlDePoker {

    private ArrayList<MesaDeJuego> Mesas = new ArrayList();
    private ArrayList<Figura> Figuras = new ArrayList(); //LAS FIGURAS SE GUARDAN CON LA PRECARGA EN ORDEN DE LA QUE MAS VALE A LA QUE MENOS

    public void RegistrarFigura(Figura f) {
        this.Figuras.add(f);
    }

    public ArrayList<MesaDeJuego> getMesas() {
        return this.Mesas;
    }

    public ArrayList<Figura> getFiguras() {
        ArrayList<Figura> copia = this.Figuras; //PARA NO TRABAJAR CON LAS ORIGINALES POR LAS DUDAS ME PARECE MEJOR SIMEPRE RETORNAR UNA COPIA DEL ORIGINAL
        return copia;
    }

    public void RegistrarMesa(MesaDeJuego mesa) throws PokerException {
        try {
            mesa.Validar();
            this.Mesas.add(mesa);
            mesa.setNumeroDeLaMesa(this.Mesas.size());
            Fachada.getInstancia().avisar(EventosGenerales.MESA_CREADA);
        } catch (PokerException ex) {
            throw new PokerException(ex.getMessage());
        }
    }

    public ArrayList<MesaDeJuego> getMesasAbiertas() {
        ArrayList<MesaDeJuego> abiertas = new ArrayList();
        for (MesaDeJuego mesa : this.Mesas) {
            if (mesa.getEstado().GetNombreEstadoDeLaMesa().equals("Abierta")) { //DEBO USAR EL ENUM DE ESTADOS PARA NO ROMPER EL PATRON
                abiertas.add(mesa);
            }
        }
        return abiertas;
    }

}
