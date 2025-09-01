package Datos;

import EntradaSalida.Consola;

public class Accion<T extends Number & Comparable> extends ActivoFinanciero<T>{
    
    private double dividendos;

//------------------------------------- CONSTRUCTOR -------------------------------------
    public Accion() {
        super();
        this.dividendos = dividendos;
    }

//---------------------------------- GETTERS Y SETTERS ----------------------------------
    public double getDividendos() {
        return dividendos;
    }

    public void setDividendos(double dividendos) {
        this.dividendos = dividendos;
    }
    
//----------------------------------- METODO HEREDADO ------------------------------------
    public double calcularRendimiento() {
        return (valorActual - valorNominal) + dividendos;
    }
    
    

//--------------------------------------- MOSTRAR ---------------------------------------
    @Override
    public String toString() {
        return "Acción: " + super.toString() + ", Dividendos: " + dividendos;
    }

//--------------------------------------- INGRESO DATOS ---------------------------------------
    public void ingresoDatos() {
        super.ingresoDatos();
        ingresoDividendos();
        
    }

    public void ingresoDividendos() {
        double divid = 0;
        boolean verif = false;
        while (!verif) {
            Consola.mostrarMensaje("Dividendos: ");
            divid = Consola.leerPtoFlotante();
            verif = Consola.VerificarDoub(divid);
        }

        setDividendos(divid);
    }

    
}
