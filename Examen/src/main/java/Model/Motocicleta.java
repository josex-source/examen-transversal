package Model;

import java.util.List;

public class Motocicleta extends Vehiculo {
    private static final List<String> USOS_VALIDOS = List.of(
            "URBANA",
            "DEPORTIVA",
            "TODOTERRENO"
    );

    private int cilindrada;
    private String tipoUso;

    public Motocicleta() {
        super();
    }

    public Motocicleta(String patente, String marca, String modelo, int anioFabricacion,
                       double kilometraje, Propietario propietario, int cilindrada,
                       String tipoUso) throws TallerException {
        super(patente, marca, modelo, anioFabricacion, kilometraje, propietario);
        setCilindrada(cilindrada);
        setTipoUso(tipoUso);
    }

    @Override
    protected boolean formatoPatenteValido(String patenteNormalizada) {
        return patenteNormalizada.matches("^[A-Z]{3}\\d{2}$");
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) throws TallerException {
        if (cilindrada < 50 || cilindrada > 2000) {
            throw new TallerException("La cilindrada debe estar entre 50 y 2000 cc.");
        }
        this.cilindrada = cilindrada;
    }

    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) throws TallerException {
        if (tipoUso == null) {
            throw new TallerException("Debe indicar el tipo de uso.");
        }
        String normalizado = tipoUso.trim().toUpperCase();
        if (!USOS_VALIDOS.contains(normalizado)) {
            throw new TallerException("Tipo de uso inválido. Use: URBANA, DEPORTIVA o TODOTERRENO.");
        }
        this.tipoUso = normalizado;
    }

    @Override
    public double calcularCostoMantencion() {
        double total = 28000.0;
        if (cilindrada > 250) {
            total += 7000.0;
        }
        return total;
    }
}