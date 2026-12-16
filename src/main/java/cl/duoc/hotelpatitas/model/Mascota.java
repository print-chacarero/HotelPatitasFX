package cl.duoc.hotelpatitas.model;

public abstract class Mascota {
    private String codigo;
    private String nombre;
    private int edad;
    private double peso;
    private int diasEstadia;
    private String estado;
    private Dueno dueno;

    public Mascota() {
    }

    public Mascota(String codigo, String nombre, int edad, double peso, int diasEstadia, String estado, Dueno dueno) {
        setCodigo(codigo);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setDiasEstadia(diasEstadia);
        setEstado(estado);
        setDueno(dueno);
    }

    public abstract int calcularCostoEstadia();

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.length() !=8) {
            throw new IllegalArgumentException("El codigo debe tener el formato PER-0001, GAT-0001 o CON-0001");
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la mascota es obligatorio");
        }
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0 || edad > 25) {
            throw new IllegalArgumentException("La edad debe estar entre 0 y 25 años");
        }
        this.edad = edad;
    }

    public double getPeso(){
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0 || peso > 80) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0 y hasta 80 kg");
        }
        this.peso = peso;
    }

    public int getDiasEstadia() {
        return diasEstadia;
    }

    public void setDiasEstadia(int diasEstadia) {
        if (diasEstadia < 1 || diasEstadia > 30) {
            throw new IllegalArgumentException("Los dias de estadia deben estar entre 1 y 30");
        }
        this.diasEstadia = diasEstadia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null) {
            throw new IllegalArgumentException("Debe seleccionar el estado");
        }
        this.estado = estado;
    }

    public Dueno getDueno() {
        return dueno;
    }
    public void setDueno(Dueno dueno) {
        if (dueno == null) {
            throw new IllegalArgumentException("Debe seleccionar el dueno");
        }
        this.dueno = dueno;
    }
}
