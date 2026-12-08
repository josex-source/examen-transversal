package Model;

public class ReparacionHardware extends OrdenReparacion {
    private boolean requiereRepuesto;
    private int cantidadPiezas;

    public ReparacionHardware() {
        super();
    }

    public ReparacionHardware(String codigoOrden, String descripcionFalla, double costoBase, Cliente cliente,
                              boolean requiereRepuesto, int cantidadPiezas) throws TallerException {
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

    public void setCantidadPiezas(int cantidadPiezas) throws TallerException {
        if (cantidadPiezas < 0 || cantidadPiezas > 20) {
            throw new TallerException("La cantidad de piezas debe estar entre 0 y 20.");
        }
        if (requiereRepuesto && cantidadPiezas == 0) {
            throw new TallerException("Si requiere repuesto, la cantidad de piezas debe ser mayor a 0.");
        }
        this.cantidadPiezas = cantidadPiezas;
    }

    @Override
    public double calcularCostoFinal() {
        return getCostoBase() + (cantidadPiezas * 15000.0);
    }
}