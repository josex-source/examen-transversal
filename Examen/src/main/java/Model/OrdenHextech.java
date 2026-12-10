package Model;

public abstract class OrdenHextech implements Facturable {
    private String codigoOrden;
    private String descripcionFalla;
    private double costoBase;
    private EstadoForja estado;
    private Invocador cliente;

    protected OrdenHextech() {
        this.estado = EstadoForja.INGRESADA;
    }

    protected OrdenHextech(String codigoOrden, String descripcionFalla, double costoBase, Invocador cliente)
            throws HextechException {
        setCodigoOrden(codigoOrden);
        setDescripcionFalla(descripcionFalla);
        setCostoBase(costoBase);
        setCliente(cliente);
        this.estado = EstadoForja.INGRESADA;
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public void setCodigoOrden(String codigoOrden) throws HextechException {
        if (codigoOrden == null || !codigoOrden.trim().matches("^ORD-\\d{3,}$")) {
            throw new HextechException("El código de orden debe tener el formato ORD-001 (prefijo ORD- seguido de números).");
        }
        this.codigoOrden = codigoOrden.trim().toUpperCase();
    }

    public String getDescripcionFalla() {
        return descripcionFalla;
    }

    public void setDescripcionFalla(String descripcionFalla) throws HextechException {
        if (descripcionFalla == null || descripcionFalla.trim().length() < 4) {
            throw new HextechException("La descripción de la falla debe tener al menos 4 caracteres.");
        }
        this.descripcionFalla = descripcionFalla.trim();
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) throws HextechException {
        if (costoBase < 0) {
            throw new HextechException("El costo base no puede ser negativo.");
        }
        this.costoBase = costoBase;
    }

    public EstadoForja getEstado() {
        return estado;
    }

    public void setEstado(EstadoForja estado) throws HextechException {
        if (estado == null) {
            throw new HextechException("El estado de la reparación no puede ser nulo.");
        }
        this.estado = estado;
    }

    public Invocador getCliente() {
        return cliente;
    }

    public void setCliente(Invocador cliente) throws HextechException {
        if (cliente == null) {
            throw new HextechException("Debe asociar una orden a un cliente válido.");
        }
        this.cliente = cliente;
    }

    public abstract double calcularCostoFinal();

    @Override
    public double calcularTotal() {
        return calcularCostoFinal();
    }
}