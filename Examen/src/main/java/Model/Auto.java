package Model;

import java.util.List;

public class Auto extends Vehiculo {
    private static final List<String> COMBUSTIBLES_VALIDOS = List.of(
            "BENCINA",
            "DIESEL",
            "ELECTRICO"
    );

    private int cantidadPuertas;
    private String combustible;

    public Auto() {
        super();
    }

    public Auto(String patente, String marca, String modelo, int anioFabricacion,
                double kilometraje, Propietario propietario, int cantidadPuertas,
                String combustible) throws TallerException {
        super(patente, marca, modelo, anioFabricacion, kilometraje, propietario);
        setCantidadPuertas(cantidadPuertas);
        setCombustible(combustible);
    }

    @Override
    protected boolean formatoPatenteValido(String patenteNormalizada) {
        return patenteNormalizada.matches("^([A-Z]{4}\\d{2}|[A-Z]{2}\\d{4})$");
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(int cantidadPuertas) throws TallerException {
        if (cantidadPuertas < 2 || cantidadPuertas > 5) {
            throw new TallerException("La cantidad de puertas debe estar entre 2 y 5.");
        }
        this.cantidadPuertas = cantidadPuertas;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) throws TallerException {
        if (combustible == null) {
            throw new TallerException("Debe indicar el tipo de combustible.");
        }
        String normalizado = combustible.trim().toUpperCase();
        if (!COMBUSTIBLES_VALIDOS.contains(normalizado)) {
            throw new TallerException("Combustible inválido. Use: BENCINA, DIESEL o ELECTRICO.");
        }
        this.combustible = normalizado;
    }

    @Override
    public double calcularCostoMantencion() {
        double total = 45000.0;
        if ("DIESEL".equals(combustible)) {
            total += 12000.0;
        } else if ("ELECTRICO".equals(combustible)) {
            total -= 10000.0;
        }
        return total;
    }
}