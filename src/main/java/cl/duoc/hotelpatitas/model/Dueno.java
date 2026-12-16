package cl.duoc.hotelpatitas.model;

public class Dueno {
    private String rut;
    private String nombreCompleto;
    private String telefono;

    public Dueno(String rut, String nombreCompleto, String telefono){
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.length() < 9 || rut.length() > 10 || !rut.contains("-")){
            throw new IllegalArgumentException("El rut debe tener formato 12345678-9");
        }
        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()){
            throw new IllegalArgumentException("El nombre completo del dueño es obligatorio");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.length() !=9){
            throw new IllegalArgumentException("El telefono debe tener 9 digitos");
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return rut + " - " + nombreCompleto;
    }
}
