package Lista;

public class Nodo<T> {
    
    private T dato;
    private Nodo<T> ps; // referencia a tipo Nodo

    public Nodo(T elem) {
    // validar el elemento
        dato = elem;
        ps = null;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public Nodo getPs() {
        return ps;
    }

    public void setPs(Nodo ps) {
        this.ps = ps;
    }
}