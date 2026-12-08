package Model;

import java.util.List;

public class ReparacionSoftware extends OrdenReparacion {
    private static final List<String> SISTEMAS_VALIDOS = List.of("WINDOWS", "LINUX", "MACOS", "ANDROID");

    private String tipoSistema;
    private int horasDiagnostico;

    public ReparacionSoftware() {
        super();
    }

    public ReparacionSoftware(String codigoOrden, String descripcionFalla, double costoBase, Cliente cliente,
                              String tipoSistema, int horasDiagnostico) throws TallerException {
        super(codigoOrden, descripcionFalla, costoBase, cliente);
        setTipoSistema(tipoSistema);
        setHorasDiagnostico(horasDiagnostico);
    }

    public String getTipoSistema() {
        return tipoSistema;
    }

    public void setTipoSistema(String tipoSistema) throws TallerException {
        if (tipoSistema == null) {
            throw new TallerException("Debe indicar el tipo de sistema.");
        }
        String normalizado = tipoSistema.trim().toUpperCase();
        if (!SISTEMAS_VALIDOS.contains(normalizado)) {
            throw new TallerException("El tipo de sistema debe ser uno de: WINDOWS, LINUX, MACOS o ANDROID.");
        }
        this.tipoSistema = normalizado;
    }

    public int getHorasDiagnostico() {
        return horasDiagnostico;
    }

    public void setHorasDiagnostico(int horasDiagnostico) throws TallerException {
        if (horasDiagnostico < 1 || horasDiagnostico > 40) {
            throw new TallerException("Las horas de diagnóstico deben estar entre 1 y 40.");
        }
        this.horasDiagnostico = horasDiagnostico;
    }

    @Override
    public double calcularCostoFinal() {
        return getCostoBase() + (horasDiagnostico * 10000.0);
    }
}