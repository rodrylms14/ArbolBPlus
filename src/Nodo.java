import java.util.ArrayList;
import java.util.List;

public class Nodo {
    
    //Representa un nodo del arbol

    boolean esHoja;
    List<Integer> listaClaves;
    List<Nodo> listaHijos;
    List<ParKV> listaPares;
    Nodo siguienteHoja;
    
    //cONSTRUCTOR
    public Nodo(boolean esHojaObj) {
        esHoja = esHojaObj;
        listaClaves = new ArrayList<>();
        listaHijos = new ArrayList<>();
        listaPares = new ArrayList<>();
        siguienteHoja = null;
    }

    //Metodo insrtar en una hoja en orden

    public void insertarClaveHoja(ParKV par) {
        int i = 0;
        while (i < listaPares.size() && par.getClave() > listaPares.get(i).getClave()) {
            i++;
        }
        if (i < listaPares.size() && par.getClave() == listaPares.get(i).getClave()) {
            listaPares.get(i).setValor(par.getValor());
        }
        else {
            listaPares.add(i, par);
        }
    }

    // Metodo - Inserta una clave en un nodo interno
    public void insertarClaveInterno(int clave, Nodo hijoizq, Nodo hijoDer) {
        int i = 0;
        while (i < listaClaves.size() && clave > listaClaves.get(i)) {
            i ++;
        }
        listaClaves.add(i, clave);

        if (listaHijos.isEmpty()) {
            listaHijos.add(hijoizq);
            listaHijos.add(hijoDer);
        }
        else {
            int idx = listaHijos.indexOf(hijoizq);
            if (idx == -1) idx = i;
            listaHijos.set(idx, hijoizq);
            listaHijos.add(idx + 1, hijoDer);
        }
    }

    // Estructura para manejar divisiones
    public static class Division {
        public final int clavePromovida;
        public final Nodo izquierda;
        public final Nodo derecha;

        public Division (int clavePromovidaObj, Nodo izquierdaObj, Nodo derechaObj) {
            clavePromovida = clavePromovidaObj;
            izquierda = izquierdaObj;
            derecha = derechaObj;
        }
    }

    // Divide el nodo si excede el orden
    public Division dividir(int m) {
        if(esHoja) {
            int mid = (listaPares.size() + 1) / 2;
            Nodo nuevaHoja = new Nodo(true);

        for (int i = mid; i < listaPares.size(); i++) {
            nuevaHoja.listaPares.add(listaPares.get(i));
        }

        while (listaPares.size() > mid) listaPares.remove(listaPares.size() - 1);
        
        nuevaHoja.siguienteHoja = siguienteHoja;
        siguienteHoja = nuevaHoja;

        int claveUp = nuevaHoja.listaPares.get(0).getClave();
        return new Division(claveUp, this, nuevaHoja);
        } else {
            int mid = listaClaves.size() / 2;
            int claveUp = listaClaves.get(mid);
            Nodo nuevoInterno = new Nodo(false);

            for (int i = mid; i < listaClaves.size(); i++) {
                nuevoInterno.listaClaves.add(listaClaves.get(i));
            }
            for (int i = mid +1; i < listaHijos.size(); i++) {
                nuevoInterno.listaHijos.add(listaHijos.get(i));
            }

            while (listaClaves.size() > mid) listaClaves.remove(listaClaves.size() - 1);
            while (listaHijos.size() > mid + 1) listaHijos.remove(listaHijos.size() - 1);

            return new Division(claveUp, this, nuevoInterno);
        }


    }
}
