package Model;

import java.time.LocalDate;
import java.util.List;

public abstract class Vehiculo implements Facturable {
    private static final List<String> ESTADOS_VALIDOS = List.of(
            "RECIBIDO",
            "EN_REPARACION",
            "LISTO",
            "ENTREGADO"
    );

    private String patente;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private double kilometraje;
    private String estado;
    private Propietario propietario;

    protected Vehiculo() {
        this.estado = "RECIBIDO";
    }

    protected Vehiculo(String patente, String marca, String modelo, int anioFabricacion,
                       double kilometraje, Propietario propietario) throws TallerException {
        setPatente(patente);
        setMarca(marca);
        setModelo(modelo);
        setAnioFabricacion(anioFabricacion);
        setKilometraje(kilometraje);
        setPropietario(propietario);
        this.estado = "RECIBIDO";
    }

    protected abstract boolean formatoPatenteValido(String patenteNormalizada);

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) throws TallerException {
        if (patente == null) {
            throw new TallerException("La patente no puede estar vacía.");
        }
        String normalizada = patente.trim().toUpperCase();
        if (!formatoPatenteValido(normalizada)) {
            throw new TallerException("La patente no cumple con el formato válido para este tipo de vehículo.");
        }
        this.patente = normalizada;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) throws TallerException {
        if (marca == null || marca.trim().isEmpty()) {
            throw new TallerException("La marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) throws TallerException {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new TallerException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) throws TallerException {
        int anioActual = LocalDate.now().getYear();
        if (anioFabricacion < 1980 || anioFabricacion > anioActual) {
            throw new TallerException("El año de fabricación debe estar entre 1980 y " + anioActual + ".");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) throws TallerException {
        if (kilometraje < 0) {
            throw new TallerException("El kilometraje no puede ser negativo.");
        }
        this.kilometraje = kilometraje;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) throws TallerException {
        if (estado == null) {
            throw new TallerException("El estado no puede estar vacío.");
        }
        String normalizado = estado.trim().toUpperCase();
        if (!ESTADOS_VALIDOS.contains(normalizado)) {
            throw new TallerException("Estado inválido. Use: RECIBIDO, EN_REPARACION, LISTO o ENTREGADO.");
        }
        this.estado = normalizado;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) throws TallerException {
        if (propietario == null) {
            throw new TallerException("Debe asociar un propietario válido.");
        }
        this.propietario = propietario;
    }
}