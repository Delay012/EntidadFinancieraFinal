package Lista;

import Datos.ActivoFinanciero;
import java.util.ArrayList;
import java.util.List;

public class Lista<T extends ActivoFinanciero<String>> {
    private List<T> activos;
    
//------------------------------------ CONSTRUCTOR -------------------------------------
    public Lista() {
        this.activos = new ArrayList<>();
    }
    

//--------------------------------- GETTERS Y SETTERS ----------------------------------
    public List<T> getActivos() {
        return activos;
    }
    
    public T obtener(int index) {
        int pos = index - 1; // ajustamos porque ArrayList empieza en 0
        if (pos >= 0 && pos < activos.size()) {
            return activos.get(pos);
        }
        return null;
    }

    public void setActivos(List<T> activos) {
        this.activos = activos;
    }
    
//------------------------------------ AGREGAR -------------------------------------
    public void agregarActivo(T activo) {
        activos.add(activo);
    }
    
//------------------------------------ MOSTRAR -------------------------------------
    public void mostrarActivos() {
        if (activos.isEmpty()) {
            System.out.println("El portafolio está vacío.");
        } else {
            int i = 1;
            for (T activo : activos) {
                System.out.print("[" + i + "] "); // mostramos índice como en el menú
                activo.mostrarResumen();
                i++;
            }
        }
    }

//------------------------------------ TAMAÑO -------------------------------------
    public int tamaño() {
        return activos.size();
    }
}
