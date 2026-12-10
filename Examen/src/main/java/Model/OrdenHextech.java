package Model;

import java.util.List;

public abstract class OrdenHextech implements Facturable {
    private static final List<String> ESTADOS_VALIDOS = List.of(
            "INGRESADA",
            "EN_FORJA",
            "LISTA_ENTREGA"
    );

    private String codigoOrden;
    private String descripcionFalla;
    private double costoBase;
    private String estado;
    private Propietario propietario;

    protected OrdenHextech() {
        this.estado = "INGRESADA";
    }

    protected OrdenHextech(String codigoOrden, String descripcionFalla, double costoBase, Propietario propietario)
            throws TallerException {
        setCodigoOrden(codigoOrden);
        setDescripcionFalla(descripcionFalla);
        setCostoBase(costoBase);
        setInvocador(propietario);
        this.estado = "INGRESADA";
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public void setCodigoOrden(String codigoOrden) throws TallerException {
        if (codigoOrden == null || !codigoOrden.trim().matches("^HEX-\\d{3,}$")) {
            throw new TallerException("El código de orden debe tener el formato HEX-001.");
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) throws TallerException {
        if (estado == null) {
            throw new TallerException("El estado no puede estar vacío.");
        }
        String normalizado = estado.trim().toUpperCase();
        if (!ESTADOS_VALIDOS.contains(normalizado)) {
            throw new TallerException("Estado inválido. Use: INGRESADA, EN_FORJA o LISTA_ENTREGA.");
        }
        this.estado = normalizado;
    }

    public Propietario getInvocador() {
        return propietario;
    }

    public void setInvocador(Propietario propietario) throws TallerException {
        if (propietario == null) {
            throw new TallerException("Debe asociar la orden a un invocador válido.");
        }
        this.propietario = propietario;
    }

    public abstract double calcularCostoFinal();

    @Override
    public double calcularTotal() {
        if (propietario == null) {
            return calcularCostoFinal();
        }
        return calcularCostoFinal() * propietario.calcularMultiplicadorTarifa();
    }
}