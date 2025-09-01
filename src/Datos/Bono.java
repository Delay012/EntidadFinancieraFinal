package Datos;

import EntradaSalida.Consola;

public class Bono<T extends Number & Comparable> extends ActivoFinanciero<T> {
    
    private double interesAnual;
    private double precioMercado;

//------------------------------------- CONSTRUCTOR -------------------------------------
    public Bono() {
        super();
        this.interesAnual = interesAnual;
        this.precioMercado = precioMercado;
    }

//---------------------------------- GETTERS Y SETTERS ----------------------------------
    public double getInteresAnual() {
        return interesAnual;
    }

    public void setInteresAnual(double interesAnual) {
        this.interesAnual = interesAnual;
    }

    public double getPrecioMercado() {
        return precioMercado;
    }

    public void setPrecioMercado(double precioMercado) {
        this.precioMercado = precioMercado;
    }
    
//----------------------------------- METODO HEREDADO ------------------------------------
    public double calcularRendimiento() {
        return (interesAnual/precioMercado)*100;
    }
    
    
//--------------------------------------- MOSTRAR ---------------------------------------
    @Override
    public String toString() {
        return "Bono: " + super.toString() + ", Interés Anual: " + interesAnual + "%";
    }

//--------------------------------------- INGRESO DATOS ---------------------------------------
    public void ingresoDatos() {
        super.ingresoDatos();
        ingresoInteresAnual();
        ingresoPrecioMercado();
        
    }
    
    public void ingresoInteresAnual() {
        double interesA = 0;
        boolean verif = false;
        while (!verif) {
            Consola.mostrarMensaje("Interes Anual: ");
            interesA = Consola.leerPtoFlotante();
            verif = Consola.VerificarDoub(interesA);
        }
        setInteresAnual(interesA);
    }

    public void ingresoPrecioMercado() {
        double precio = 0;
        boolean verif = false;
        while (!verif) {
            Consola.mostrarMensaje("Precio del Mercado: ");
            precio = Consola.leerPtoFlotante();
            verif = Consola.VerificarDoub(precio);
        }
        setPrecioMercado(precio);
    }

}
