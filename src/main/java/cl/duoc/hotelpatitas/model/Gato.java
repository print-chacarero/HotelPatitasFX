package cl.duoc.hotelpatitas.model;

public class Gato extends Mascota implements Banable {
    private String tipoPelaje;
    private boolean esInterior;

    public Gato(String codigo, String nombre, int edad, double peso, int diasEstadia, String estado, Dueno dueno, String tipoPelaje, boolean esInterior) {
        super(codigo, nombre, edad, peso, diasEstadia, estado, dueno);
        if (!codigo.startsWith("GAT-")) {
            throw new IllegalArgumentException("EL codigo de un gato debe empezar con GAT-");
        }
        setTipoPelaje(tipoPelaje);
        this.esInterior = esInterior;
    }

    @Override
    public int calcularCostoEstadia(){
        int costo = 12000 * getDiasEstadia();
        if (tipoPelaje.equals("Largo")) {
            costo = costo + 2000 * getDiasEstadia();
        }
        return costo;
    }

    @Override
    public int calcularCostoBano() {
        return 10000;
    }

    public String getTipoPelaje() {
        return tipoPelaje;
    }

    public void setTipoPelaje(String tipoPelaje) {
        if (tipoPelaje == null) {
            throw new IllegalArgumentException("Debe seleccionar el tipo de pelaje");
        }
        this.tipoPelaje = tipoPelaje;
    }

    public boolean isEsInterior() {
        return esInterior;
    }

    public void setEsInterior(boolean esInterior) {
        this.esInterior = esInterior;
    }
}
