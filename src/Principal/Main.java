package Principal;

import EntradaSalida.Consola;
import Lista.Lista;
import Datos.ActivoFinanciero;
import Datos.Accion;
import Datos.Bono;
import Datos.FondoComun;
import Excepciones.TipoActivoInvalidoException;
import Excepciones.ValorInvalidoException;

public class Main {
    
    Lista<ActivoFinanciero<String>> portafolio = new Lista<>();

//------------------------------------ MENU -------------------------------------
    public void opciones() {
        Consola.mostrarMensaje("""
                               -------------------------------------
                               \n=== MENÚ PORTAFOLIO ===
                               -------------------------------------
                               Seleccione una opcion:
                               1) Crear un activo financiero
                               2) Evaluar rendimiento de un activo
                               3) Comparar dos activos
                               4) Mostrar resumen de un activo
                               5) Mostrar portafolio completo
                               0) Salir
                               opcion: """);
    }
    
    public void menu(){
        int opcion;
        do{
            opciones();
            opcion = Consola.leerInt();
            
            switch (opcion) {
                case 1:
                    crearActivo();
                    break;
                case 2:
                    evaluarRendimiento();
                    break;
                case 3:
                    compararAct();
                    break;
                case 4:
                    mostrarResumenA();
                    break;
                case 5:
                    mostrarCompleto();
                    break;
                default:
                    Consola.mostrarMensaje("Opcion incorrecta, ingrese nuevamente por favor");
                    break;
            }
            
        }while(opcion != 0);
        
    }

    
//------------------------------------ CREAR-ACTIVO -------------------------------------
    public void crearActivo() {
        int tipo = 0;
        ActivoFinanciero<String> activo = null;

        Consola.mostrarMensaje("""
                               Tipo de activo:
                               1) Acción
                               2) Bono
                               3) Fondo Común
                               opcion: 
                               """);

        while (tipo < 1 || tipo > 3) {
            tipo = Consola.leerInt();
            if (tipo == 1 || tipo == 2 || tipo == 3) {
                if (tipo == 1) {
                    activo = new Accion();
                } else {
                    if (tipo == 2) {
                        activo = new Bono();
                    } else {
                        activo = new FondoComun();
                    }
                }

            } else {
                Consola.mostrarMensaje("Opcion incorrecta, ingrese nuevamente por favor");
            }
        }

        activo.ingresoDatos(); //SE PUEDE INGRESAR NOMBRE VACIO VER LE VERIFICAR DE CONSOLA

        if (activo != null) {
            portafolio.agregarActivo(activo);
            System.out.println("-*-*-*-Activo agregado al portafolio-*-*-*-");
        }

    }
    
    
//------------------------------------ RENDIMIENTO -------------------------------------
    public void evaluarRendimiento(){
        System.out.println("Ingrese número del activo (1.." + portafolio.tamaño() + "): ");
        int act = Consola.leerInt();
        ActivoFinanciero<String> activo = portafolio.obtener(act);
        
        if (activo != null) {
            activo.mostrarResumen();
            System.out.println("Rendimiento: " + activo.calcularRendimiento());
        } else {
            System.out.println("Activo no encontrado.");
        }
    }
    
    
//------------------------------------ COMPARAR -------------------------------------
    public void compararAct(){
        
    }
    

//------------------------------------ MOSTRAR-ACTIVO -------------------------------------
    public void mostrarResumenA(){
        System.out.println("Ingrese número del activo (1.." + portafolio.tamaño() + "): ");
        int act = Consola.leerInt();
        ActivoFinanciero<String> activo = portafolio.obtener(act);
        
        if (activo != null) {
            activo.mostrarResumen();
        } else {
            System.out.println("Activo no encontrado.");
        }
    }
    
    
//------------------------------------ MOSTRAR-TODOS -------------------------------------
    public void mostrarCompleto(){
        Consola.mostrarMensaje("======== PORTAFOLIO COMPLETO ========");
        portafolio.mostrarActivos();
        
    }
    
    
//------------------------------------ MAIN -------------------------------------
    public static void main(String[] args) {
        Main app = new Main();
        app.menu();
    }
    
}
