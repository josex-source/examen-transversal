package Model;

public class Camion extends Vehiculo {
    private double capacidadCargaToneladas;
    private int cantidadEjes;

    public Camion() {
        super();
    }

    public Camion(String patente, String marca, String modelo, int anioFabricacion,
                  double kilometraje, Propietario propietario, double capacidadCargaToneladas,
                  int cantidadEjes) throws TallerException {
        super(patente, marca, modelo, anioFabricacion, kilometraje, propietario);
        setCapacidadCargaToneladas(capacidadCargaToneladas);
        setCantidadEjes(cantidadEjes);
    }

    @Override
    protected boolean formatoPatenteValido(String patenteNormalizada) {
        return patenteNormalizada.matches("^([A-Z]{4}\\d{2}|[A-Z]{2}\\d{4})$");
    }

    public double getCapacidadCargaToneladas() {
        return capacidadCargaToneladas;
    }

    public void setCapacidadCargaToneladas(double capacidadCargaToneladas) throws TallerException {
        if (capacidadCargaToneladas <= 0 || capacidadCargaToneladas > 45) {
            throw new TallerException("La capacidad de carga debe ser mayor a 0 y hasta 45 toneladas.");
        }
        this.capacidadCargaToneladas = capacidadCargaToneladas;
    }

    public int getCantidadEjes() {
        return cantidadEjes;
    }

    public void setCantidadEjes(int cantidadEjes) throws TallerException {
        if (cantidadEjes < 2 || cantidadEjes > 9) {
            throw new TallerException("La cantidad de ejes debe estar entre 2 y 9.");
        }
        this.cantidadEjes = cantidadEjes;
    }

    @Override
    public double calcularCostoMantencion() {
        return 80000.0 + (cantidadEjes * 15000.0);
    }
}
