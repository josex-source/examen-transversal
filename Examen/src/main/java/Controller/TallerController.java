package Controller;

import DAO.VehiculoDAO;
import Model.Auto;
import Model.Camion;
import Model.Motocicleta;
import Model.Propietario;
import Model.TallerException;
import Model.Vehiculo;

import java.util.List;
import java.util.stream.Collectors;

public class TallerController {
    private static final int LIMITE_POR_PROPIETARIO = 3;
    private static final int CAPACIDAD_MAX_AUTO = 10;
    private static final int CAPACIDAD_MAX_MOTO = 6;
    private static final int CAPACIDAD_MAX_CAMION = 3;

    private final VehiculoDAO vehiculoDAO;

    public TallerController() {
        this.vehiculoDAO = new VehiculoDAO();
    }

    public TallerController(VehiculoDAO vehiculoDAO) {
        this.vehiculoDAO = vehiculoDAO;
    }

    public void registrarVehiculo(Vehiculo vehiculo) throws TallerException {
        if (vehiculo == null) {
            throw new TallerException("Debe ingresar los datos del vehículo.");
        }
        List<Vehiculo> actuales = vehiculoDAO.listarTodos();

        validarLimitePropietario(actuales, vehiculo.getPropietario().getRut());
        validarCapacidadTipo(actuales, vehiculo);

        vehiculo.setEstado("RECIBIDO");
        vehiculoDAO.insertar(vehiculo);
    }

    public Auto crearAuto(String patente, String marca, String modelo, int anio, double km,
                          String rut, String nombrePropietario, String telefono,
                          int cantidadPuertas, String combustible) throws TallerException {
        Propietario prop = new Propietario(rut, nombrePropietario, telefono);
        return new Auto(patente, marca, modelo, anio, km, prop, cantidadPuertas, combustible);
    }

    public Motocicleta crearMotocicleta(String patente, String marca, String modelo, int anio, double km,
                                        String rut, String nombrePropietario, String telefono,
                                        int cilindrada, String tipoUso) throws TallerException {
        Propietario prop = new Propietario(rut, nombrePropietario, telefono);
        return new Motocicleta(patente, marca, modelo, anio, km, prop, cilindrada, tipoUso);
    }

    public Camion crearCamion(String patente, String marca, String modelo, int anio, double km,
                              String rut, String nombrePropietario, String telefono,
                              double capacidadCarga, int cantidadEjes) throws TallerException {
        Propietario prop = new Propietario(rut, nombrePropietario, telefono);
        return new Camion(patente, marca, modelo, anio, km, prop, capacidadCarga, cantidadEjes);
    }

    public List<Vehiculo> obtenerVehiculos() throws TallerException {
        return vehiculoDAO.listarTodos();
    }

    public List<Vehiculo> buscarVehiculos(String filtro) throws TallerException {
        List<Vehiculo> todos = vehiculoDAO.listarTodos();
        if (filtro == null || filtro.trim().isEmpty()) {
            return todos;
        }
        String texto = filtro.trim().toLowerCase();

        return todos.stream()
                .filter(v -> v.getPatente().toLowerCase().contains(texto)
                        || v.getPropietario().getRut().toLowerCase().contains(texto)
                        || v.getPropietario().getNombreCompleto().toLowerCase().contains(texto)
                        || v.getPropietario().getTelefono().toLowerCase().contains(texto))
                .collect(Collectors.toList());
    }

    public void actualizarVehiculo(Vehiculo vehiculo) throws TallerException {
        if (vehiculo == null) {
            throw new TallerException("Seleccione un vehículo para editar.");
        }
        vehiculoDAO.actualizar(vehiculo);
    }

    public void eliminarVehiculo(String patente) throws TallerException {
        vehiculoDAO.eliminar(patente);
    }

    private void validarLimitePropietario(List<Vehiculo> actuales, String rut) throws TallerException {
        long cantidad = actuales.stream()
                .filter(v -> v.getPropietario().getRut().equalsIgnoreCase(rut.trim()))
                .count();
        if (cantidad >= LIMITE_POR_PROPIETARIO) {
            throw new TallerException("El propietario ya alcanzó el máximo de " + LIMITE_POR_PROPIETARIO + " vehículos registrados.");
        }
    }

    private void validarCapacidadTipo(List<Vehiculo> actuales, Vehiculo nuevo) throws TallerException {
        if (nuevo instanceof Auto) {
            long activos = actuales.stream()
                    .filter(v -> v instanceof Auto && !"ENTREGADO".equalsIgnoreCase(v.getEstado()))
                    .count();
            if (activos >= CAPACIDAD_MAX_AUTO) {
                throw new TallerException("Se alcanzó la capacidad máxima de " + CAPACIDAD_MAX_AUTO + " autos sin entregar.");
            }
        } else if (nuevo instanceof Motocicleta) {
            long activos = actuales.stream()
                    .filter(v -> v instanceof Motocicleta && !"ENTREGADO".equalsIgnoreCase(v.getEstado()))
                    .count();
            if (activos >= CAPACIDAD_MAX_MOTO) {
                throw new TallerException("Se alcanzó la capacidad máxima de " + CAPACIDAD_MAX_MOTO + " motocicletas sin entregar.");
            }
        } else if (nuevo instanceof Camion) {
            long activos = actuales.stream()
                    .filter(v -> v instanceof Camion && !"ENTREGADO".equalsIgnoreCase(v.getEstado()))
                    .count();
            if (activos >= CAPACIDAD_MAX_CAMION) {
                throw new TallerException("Se alcanzó la capacidad máxima de " + CAPACIDAD_MAX_CAMION + " camiones sin entregar.");
            }
        }
    }
}