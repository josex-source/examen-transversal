package Model;

public abstract class OrdenReparacion implements Facturable {
    private String codigoOrden;
    private String descripcionFalla;
    private double costoBase;
    private EstadoReparacion estado;
    private Cliente cliente;

    protected OrdenReparacion() {
        this.estado = EstadoReparacion.INGRESADA;
    }

    protected OrdenReparacion(String codigoOrden, String descripcionFalla, double costoBase, Cliente cliente)
            throws TallerException {
        setCodigoOrden(codigoOrden);
        setDescripcionFalla(descripcionFalla);
        setCostoBase(costoBase);
        setCliente(cliente);
        this.estado = EstadoReparacion.INGRESADA;
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public void setCodigoOrden(String codigoOrden) throws TallerException {
        if (codigoOrden == null || !codigoOrden.trim().matches("^ORD-\\d{3,}$")) {
            throw new TallerException("El código de orden debe tener el formato ORD-001 (prefijo ORD- seguido de números).");
        }
        this.codigoOrden = codigoOrden.trim().toUpperCase();
    }

    public String getDescripcionFalla() {
        return descripcionFalla;
    }

    public void setDescripcionFalla(String descripcionFalla) throws TallerException {
        if (descripcionFalla == null || descripcionFalla.trim().length() < 4) {
            throw new TallerException("La descripción de la falla debe tener al menos 4 caracteres.");
        }
        this.descripcionFalla = descripcionFalla.trim();
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) throws TallerException {
        if (costoBase < 0) {
            throw new TallerException("El costo base no puede ser negativo.");
        }
        this.costoBase = costoBase;
    }

    public EstadoReparacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoReparacion estado) throws TallerException {
        if (estado == null) {
            throw new TallerException("El estado de la reparación no puede ser nulo.");
        }
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) throws TallerException {
        if (cliente == null) {
            throw new TallerException("Debe asociar una orden a un cliente válido.");
        }
        this.cliente = cliente;
    }

    public abstract double calcularCostoFinal();

    @Override
    public double calcularTotal() {
        return calcularCostoFinal();
    }
}