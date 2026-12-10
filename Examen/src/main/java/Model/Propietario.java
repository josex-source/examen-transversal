package Model;

public class Propietario {
    private String rut;
    private String nombreCompleto;
    private String telefono;

    public Propietario() {
    }

    public Propietario(String rut, String nombreCompleto, String telefono) throws TallerException {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) throws TallerException {
        if (rut == null || rut.trim().isEmpty()) {
            throw new TallerException("El RUT no puede estar vacío.");
        }
        this.rut = rut.trim().toUpperCase();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) throws TallerException {
        if (nombreCompleto == null || nombreCompleto.trim().length() < 3) {
            throw new TallerException("El nombre completo debe tener al menos 3 caracteres.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) throws TallerException {
        if (telefono == null || !telefono.trim().matches("^\\d{9}$")) {
            throw new TallerException("El teléfono debe tener exactamente 9 dígitos.");
        }
        this.telefono = telefono.trim();
    }
}