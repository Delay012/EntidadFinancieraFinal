package Datos;

import EntradaSalida.Consola;

public class FondoComun<T extends Number & Comparable> extends ActivoFinanciero<T> {
    
    //Porq la variable riesgo?
    private double valorCuotaActual;
    private int cantidadCuotas;

//------------------------------------- CONSTRUCTOR -------------------------------------
    public FondoComun() {    
        super();
        this.valorCuotaActual = valorCuotaActual;
        this.cantidadCuotas = cantidadCuotas;
    }
    
//---------------------------------- GETTERS Y SETTERS ----------------------------------
    public double getValorCuotaActual() {
        return valorCuotaActual;
    }

    public void setValorCuotaActual(double valorCuotaActual) {
        this.valorCuotaActual = valorCuotaActual;
    }

    public int getCantidadCuotas() {
        return cantidadCuotas;
    }

    public void setCantidadCuotas(int cantidadCuotas) {
        this.cantidadCuotas = cantidadCuotas;
    }   
    
//----------------------------------- METODO HEREDADO ------------------------------------
    public double calcularRendimiento() {
        double valorTotal = valorCuotaActual * cantidadCuotas;
        return ((valorTotal - valorNominal) / valorNominal) * 100;
    }

//--------------------------------------- MOSTRAR ---------------------------------------
    @Override
    public String toString() {
        return "Fondo Común: " + super.toString() + "valor Cuota Actual: "+ valorCuotaActual + " cantidad Cuotas: " + cantidadCuotas + "%";
    }
     
//--------------------------------------- INGRESO DATOS ---------------------------------------
    public void ingresoDatos() {
        super.ingresoDatos();
        ingresoVCA();
        ingresoCantCuotas();
        
    }
    
    public void ingresoVCA() {
        double VCA = 0;
        boolean verif = false;
        while (!verif) {
            Consola.mostrarMensaje("Valor Cuota Actual: ");
            VCA = Consola.leerPtoFlotante();
            verif = Consola.VerificarDoub(VCA);
        }
        setValorCuotaActual(VCA);
    }
    
    public void ingresoCantCuotas() {
        int cantC = 0;
        boolean verif = false;
        while (!verif) {
            Consola.mostrarMensaje("Cantidad Cuotas: ");
            cantC = Consola.leerInt();
            verif = Consola.VerificarInt(cantC);
        }
        setCantidadCuotas(cantC);
    }
}
