package Model;

public class Cliente {
    private String idCliente;
    private String nombre;
    private String telefono;
    private String correo;

    public Cliente() {
    }

    public Cliente(String idCliente, String nombre, String telefono, String correo) throws TallerException {
        setIdCliente(idCliente);
        setNombre(nombre);
        setTelefono(telefono);
        setCorreo(correo);
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) throws TallerException {
        if (idCliente == null || idCliente.trim().isEmpty()) {
            throw new TallerException("El ID o RUT del cliente no puede estar vacío.");
        }
        this.idCliente = idCliente.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws TallerException {
        if (nombre == null || nombre.trim().length() < 2) {
            throw new TallerException("El nombre del cliente debe tener al menos 2 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) throws TallerException {
        if (telefono == null || telefono.trim().length() < 7) {
            throw new TallerException("Ingrese un teléfono válido de al menos 7 dígitos.");
        }
        this.telefono = telefono.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) throws TallerException {
        if (correo == null || !correo.contains("@") || !correo.contains(".")) {
            throw new TallerException("Ingrese un correo electrónico válido (debe contener '@' y '.').");
        }
        this.correo = correo.trim();
    }
}