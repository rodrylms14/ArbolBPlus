import java.util.ArrayList;
import java.util.List;

public class ArbolBMas {
    //Clase principal del arbol 

    private Nodo raiz;
    private final int m; //orden del arbol 

    public ArbolBMas(int m) {
        if (m < 3) throw new IllegalArgumentException("El oreden debe ser al menos 3.");
        this.m = m;
        raiz = new Nodo(true);
    }

    public void insertar (int clave, String valor) {
        Nodo hoja = buscarHoja(raiz, clave);
        hoja.insertarClaveHoja(new ParKV(clave, valor));

        if(hoja.listaPares.size() > m - 1) {
            Nodo.Division div = hoja.dividir(m);

            if(hoja == raiz) {
                Nodo nuevaRaiz = new Nodo(false);
                nuevaRaiz.listaClaves.add(div.clavePromovida);
                nuevaRaiz.listaHijos.add(div.izquierda);
                nuevaRaiz.listaHijos.add(div.derecha);
                raiz = nuevaRaiz;
            } else {
                propagarDivision(raiz, div);
            }
        }
    }

    public String buscar(int clave) {
        Nodo hoja = buscarHoja(raiz, clave);
        for (ParKV par : hoja.listaPares) {
            if (par.getClave() == clave) return par.getValor();
        }
        return null;
    }

    public List<ParKV> recorrer (int ClaveInicio, int n) {
        List<ParKV> res = new ArrayList<>();
        Nodo hoja = buscarHoja(raiz, ClaveInicio);
        int i = 0;
        while (i< hoja.listaPares.size() && hoja.listaPares.get(i).getClave() < ClaveInicio) i ++;

        while (res.size() < n && hoja != null) {
            while (res.size() < n && i < hoja.listaPares.size()) {
                res.add(hoja.listaPares.get(i));
                i++;
            }
            hoja = hoja.siguienteHoja;
            i = 0;
        }
        return res;
    }

    private Nodo buscarHoja(Nodo actual, int clave) {
        if (actual.esHoja) return actual;
        int i = 0;
        while (i < actual.listaClaves.size() && clave >= actual.listaClaves.get(i)) i++;
        return buscarHoja(actual.listaHijos.get(i), clave);
    }

    private boolean propagarDivision (Nodo actual, Nodo.Division division) {
        if (actual.esHoja) return false;

        for ( int i = 0; i < actual.listaHijos.size(); i++) {
            Nodo hijo = actual.listaHijos.get(i);
            if (hijo == division.izquierda || contiene(hijo, division.izquierda)) {
                actual.insertarClaveInterno(division.clavePromovida, division.izquierda, division.derecha);

                if (actual.listaClaves.size() > m-1) {
                    Nodo.Division div2 = actual.dividir(m);
                    if(actual == raiz) {
                        Nodo nuevaRaiz = new Nodo(false);
                        nuevaRaiz.listaClaves.add(div2.clavePromovida);
                        nuevaRaiz.listaHijos.add(div2.izquierda);
                        nuevaRaiz.listaHijos.add(div2.derecha);
                        raiz = nuevaRaiz;
                    } else {
                        propagarDivision(raiz, div2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    private boolean contiene(Nodo raizSub, Nodo objetivo) {
        if (raizSub == objetivo) return true;
        if (raizSub.esHoja) return false;
        for (Nodo h : raizSub.listaHijos) if (contiene(h, objetivo)) return true;
        return false;
    }
}
