package Datos;

import EntradaSalida.Consola;
import Excepciones.ValorInvalidoException;
import Principal.Operable;

public abstract class ActivoFinanciero<T extends Number & Comparable> implements Operable<T> {
    protected String nombre;
    protected double valorNominal;
    protected double valorActual;

    //------------------------------------- CONSTRUCTOR -------------------------------------
    public ActivoFinanciero() {
        this.nombre = nombre;
        this.valorNominal = valorNominal;
        this.valorActual = valorActual;
    }

    //---------------------------------- GETTERS Y SETTERS ----------------------------------
    public String getNombre() {
        return nombre;
    }

    private void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getValorNominal() {
        return valorNominal;
    }

    private void setValorNominal(double valorNominal) {
        this.valorNominal = valorNominal;
    }

    public double getValorActual() {
        return valorActual;
    }

    private void setValorActual(double valorActual) {
        this.valorActual = valorActual;
    }

    //--------------------------- METODOS-RENDIMIENTOS-COMPARAR ----------------------------
    public abstract double calcularRendimiento();


    /***public int compararValor(ActivoFinanciero<T> otro) {
     return Double.compare(this.valorActual, otro.valorActual);
     }**/


//--------------------------------------- MOSTRAR ---------------------------------------
    public void mostrarResumen() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return  nombre + " [Nominal: " + valorNominal + ", Actual: " + valorActual + "]";
    }

    //--------------------------------------- INGRESO DATOS ---------------------------------------
    public void ingresoDatos(){
        ingresoNombre();
        ingresoVN();
        ingresoVA();

    }

    public void ingresoNombre() {
        String nom = " ";
        boolean verif = false;
        while (!verif) {
            Consola.mostrarMensaje("Nombre: ");
            nom = Consola.leerString();
            verif = Consola.VerificarStr(nom);
        }
        setNombre(nom);
    }

    public void ingresoVN() {
        double VN = 0;
        boolean verif = false;

        while (!verif) {
            try{
                Consola.mostrarMensaje("Valor Nominal: ");
                VN = Consola.leerPtoFlotante();
                verif = Consola.VerificarDoub(VN);
                if (!verif){
                    throw new ValorInvalidoException("Valor inválido");
                }
            } catch (ValorInvalidoException e) {
                System.out.println(e);
            }
        }
        setValorNominal(VN);
    }

    public void ingresoVA() {
        double VA = 0;
        boolean verif = false;
        while (!verif) {
            Consola.mostrarMensaje("Valor Actual: ");
            VA = Consola.leerPtoFlotante();
            verif = Consola.VerificarDoub(VA);
        }
        setValorActual(VA);
    }

}
