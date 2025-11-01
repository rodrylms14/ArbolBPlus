public class ParKV {
    
    // Esta clase represetna un par clave-valor 

    private int clave;
    private String valor;

    public ParKV (int claveObj, String valorObj) {
        clave = claveObj;
        valor = valorObj;
    }

    public int getClave() {
        return clave;
    }
    public String getValor () {
        return valor;
    }

    public void setValor (String nuevoValor) {
        valor = nuevoValor;
    }

    public String toString() {
        return "Clave: " + clave +
                "\n Valor: " + valor;
    }

}
