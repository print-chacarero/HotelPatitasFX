package cl.duoc.hotelpatitas.model;

public class Conejo extends Mascota {

    private String tamanoJaula;
    private boolean requiereHeno;

    public Conejo(String codigo, String nombre, int edad, double peso, int diasEstadia, String estado, Dueno dueno, String tamanoJaula, boolean requiereHeno) {
        super(codigo, nombre, edad, peso, diasEstadia, estado, dueno);
        if (!codigo.startsWith("CON-")) {
            throw new IllegalArgumentException("El codigo de un conejo debe empezar con CON-");
        }
        setTamanoJaula(tamanoJaula);
        this.requiereHeno = requiereHeno;
    }

    @Override
    public int calcularCostoEstadia() {
        int costo = 8000 * getDiasEstadia();
        if (tamanoJaula.equals("Grande")) {
            costo = costo + 2000 * getDiasEstadia();
        }
        return costo;
    }

    public String getTamanoJaula() {
        return tamanoJaula;
    }

    public void setTamanoJaula(String tamanoJaula) {
        if (tamanoJaula == null) {
            throw new IllegalArgumentException("Debe seleccionar el tamaño de jaula del conejo");
        }
        this.tamanoJaula = tamanoJaula;
    }

    public boolean isRequiereHeno() {
        return requiereHeno;
    }

    public void setRequiereHeno(boolean requiereHeno) {
        this.requiereHeno = requiereHeno;
    }
}
