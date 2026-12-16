package cl.duoc.hotelpatitas.model;

public class Perro extends Mascota implements Banable {
    private String tamano;
    private boolean requierePaseo;

    public Perro(String codigo, String nombre, int edad, double peso, int diasEstadia, String estado, Dueno dueno, String tamano, boolean requierePaseo) {
        super(codigo, nombre, edad, peso, diasEstadia, estado, dueno);
        if (!codigo.startsWith("PER-")) {
            throw new IllegalArgumentException("El codigo de un perro debe empezar con PER-");
        }
        setTamano(tamano);
        this.requierePaseo = requierePaseo;
    }

    @Override
    public int calcularCostoEstadia() {
        int costo = 15000 * getDiasEstadia();
        if (tamano.equals("Grande")) {
            costo = costo + 5000 * getDiasEstadia();
        }
        if (requierePaseo) {
            costo = costo + 3000 * getDiasEstadia();
        }
        return costo;
    }

    @Override
    public int calcularCostoBano() {
        if (tamano.equals("Grande")) {
            return 12000;
        }
        return 8000;
    }

    public String getTamano(){
        return tamano;
    }

    public void setTamano(String tamano) {
        if (tamano == null) {
            throw new IllegalArgumentException("Debe seleccionar el tamaño del perro");
        }
        this.tamano = tamano;
    }

    public boolean isRequierePaseo() {
        return requierePaseo;
    }

    public void setRequierePaseo(boolean requierePaseo) {
        this.requierePaseo = requierePaseo;
    }
}
