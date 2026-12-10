package Model;

public class Invocador {
    private String idCliente;
    private String nombre;
    private String telefono;
    private String correo;

    public Invocador() {
    }

    public Invocador(String idCliente, String nombre, String telefono, String correo) throws HextechException {
        setIdCliente(idCliente);
        setNombre(nombre);
        setTelefono(telefono);
        setCorreo(correo);
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) throws HextechException {
        if (idCliente == null || idCliente.trim().isEmpty()) {
            throw new HextechException("El ID o RUT del cliente no puede estar vacío.");
        }
        this.idCliente = idCliente.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws HextechException {
        if (nombre == null || nombre.trim().length() < 2) {
            throw new HextechException("El nombre del cliente debe tener al menos 2 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) throws HextechException {
        if (telefono == null || telefono.trim().length() < 7) {
            throw new HextechException("Ingrese un teléfono válido de al menos 7 dígitos.");
        }
        this.telefono = telefono.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) throws HextechException {
        if (correo == null || !correo.contains("@") || !correo.contains(".")) {
            throw new HextechException("Ingrese un correo electrónico válido (debe contener '@' y '.').");
        }
        this.correo = correo.trim();
    }
}