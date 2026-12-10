package Model;

import java.util.List;

public class CalibracionRunica extends OrdenHextech {
    private static final List<String> SISTEMAS_VALIDOS = List.of("WINDOWS", "LINUX", "MACOS", "ANDROID");

    private String tipoSistema;
    private int horasDiagnostico;

    public CalibracionRunica() {
        super();
    }

    public CalibracionRunica(String codigoOrden, String descripcionFalla, double costoBase, Invocador cliente,
                             String tipoSistema, int horasDiagnostico) throws HextechException {
        super(codigoOrden, descripcionFalla, costoBase, cliente);
        setTipoSistema(tipoSistema);
        setHorasDiagnostico(horasDiagnostico);
    }

    public String getTipoSistema() {
        return tipoSistema;
    }

    public void setTipoSistema(String tipoSistema) throws HextechException {
        if (tipoSistema == null) {
            throw new HextechException("Debe indicar el tipo de sistema.");
        }
        String normalizado = tipoSistema.trim().toUpperCase();
        if (!SISTEMAS_VALIDOS.contains(normalizado)) {
            throw new HextechException("El tipo de sistema debe ser uno de: WINDOWS, LINUX, MACOS o ANDROID.");
        }
        this.tipoSistema = normalizado;
    }

    public int getHorasDiagnostico() {
        return horasDiagnostico;
    }

    public void setHorasDiagnostico(int horasDiagnostico) throws HextechException {
        if (horasDiagnostico < 1 || horasDiagnostico > 40) {
            throw new HextechException("Las horas de diagnóstico deben estar entre 1 y 40.");
        }
        this.horasDiagnostico = horasDiagnostico;
    }

    @Override
    public double calcularCostoFinal() {
        return getCostoBase() + (horasDiagnostico * 10000.0);
    }
}