package Model;

public class ReparacionNucleo extends OrdenHextech {
    private boolean requiereRepuesto;
    private int cantidadPiezas;

    public ReparacionNucleo() {
        super();
    }

    public ReparacionNucleo(String codigoOrden, String descripcionFalla, double costoBase, Invocador cliente,
                            boolean requiereRepuesto, int cantidadPiezas) throws HextechException {
        super(codigoOrden, descripcionFalla, costoBase, cliente);
        setRequiereRepuesto(requiereRepuesto);
        setCantidadPiezas(cantidadPiezas);
    }

    public boolean isRequiereRepuesto() {
        return requiereRepuesto;
    }

    public void setRequiereRepuesto(boolean requiereRepuesto) {
        this.requiereRepuesto = requiereRepuesto;
    }

    public int getCantidadPiezas() {
        return cantidadPiezas;
    }

    public void setCantidadPiezas(int cantidadPiezas) throws HextechException {
        if (cantidadPiezas < 0 || cantidadPiezas > 20) {
            throw new HextechException("La cantidad de piezas debe estar entre 0 y 20.");
        }
        if (requiereRepuesto && cantidadPiezas == 0) {
            throw new HextechException("Si requiere repuesto, la cantidad de piezas debe ser mayor a 0.");
        }
        this.cantidadPiezas = cantidadPiezas;
    }

    @Override
    public double calcularCostoFinal() {
        return getCostoBase() + (cantidadPiezas * 15000.0);
    }
}