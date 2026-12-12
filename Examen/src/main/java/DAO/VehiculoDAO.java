package DAO;

//import Conexion.ConexionDB;
import Conexion.ConexionDB;
import Model.Auto;
import Model.Camion;
import Model.Motocicleta;
import Model.Propietario;
import Model.TallerException;
import Model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    public void insertar(Vehiculo vehiculo) throws TallerException {
        if (vehiculo == null) {
            throw new TallerException("No hay datos de vehículo para registrar.");
        }
        if (existePatente(vehiculo.getPatente())) {
            throw new TallerException("Ya existe un vehículo registrado con la patente " + vehiculo.getPatente() + ".");
        }

        String sql = "INSERT INTO vehiculos (" +
                "patente, tipo_vehiculo, marca, modelo, anio_fabricacion, kilometraje, estado, " +
                "rut_propietario, nombre_propietario, telefono_propietario, " +
                "cantidad_puertas, combustible, cilindrada, tipo_uso, capacidad_carga, cantidad_ejes" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getPatente());
            ps.setString(2, obtenerTipo(vehiculo));
            ps.setString(3, vehiculo.getMarca());
            ps.setString(4, vehiculo.getModelo());
            ps.setInt(5, vehiculo.getAnioFabricacion());
            ps.setDouble(6, vehiculo.getKilometraje());
            ps.setString(7, vehiculo.getEstado());
            ps.setString(8, vehiculo.getPropietario().getRut());
            ps.setString(9, vehiculo.getPropietario().getNombreCompleto());
            ps.setString(10, vehiculo.getPropietario().getTelefono());

            if (vehiculo instanceof Auto auto) {
                ps.setInt(11, auto.getCantidadPuertas());
                ps.setString(12, auto.getCombustible());
                ps.setNull(13, java.sql.Types.INTEGER);
                ps.setNull(14, java.sql.Types.VARCHAR);
                ps.setNull(15, java.sql.Types.DOUBLE);
                ps.setNull(16, java.sql.Types.INTEGER);
            } else if (vehiculo instanceof Motocicleta moto) {
                ps.setNull(11, java.sql.Types.INTEGER);
                ps.setNull(12, java.sql.Types.VARCHAR);
                ps.setInt(13, moto.getCilindrada());
                ps.setString(14, moto.getTipoUso());
                ps.setNull(15, java.sql.Types.DOUBLE);
                ps.setNull(16, java.sql.Types.INTEGER);
            } else if (vehiculo instanceof Camion camion) {
                ps.setNull(11, java.sql.Types.INTEGER);
                ps.setNull(12, java.sql.Types.VARCHAR);
                ps.setNull(13, java.sql.Types.INTEGER);
                ps.setNull(14, java.sql.Types.VARCHAR);
                ps.setDouble(15, camion.getCapacidadCargaToneladas());
                ps.setInt(16, camion.getCantidadEjes());
            }

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new TallerException("Error al guardar el vehículo en la base de datos: " + e.getMessage());
        }
    }

    public List<Vehiculo> listarTodos() throws TallerException {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearVehiculo(rs));
            }
        } catch (SQLException e) {
            throw new TallerException("Error al consultar los vehículos: " + e.getMessage());
        }
        return lista;
    }

    public void actualizar(Vehiculo vehiculo) throws TallerException {
        if (vehiculo == null) {
            throw new TallerException("No hay datos de vehículo para actualizar.");
        }

        // La patente va en el WHERE y NO en el SET para impedir que se modifique (RF4 / C5)
        String sql = "UPDATE vehiculos SET " +
                "marca = ?, modelo = ?, anio_fabricacion = ?, kilometraje = ?, estado = ?, " +
                "rut_propietario = ?, nombre_propietario = ?, telefono_propietario = ?, " +
                "cantidad_puertas = ?, combustible = ?, cilindrada = ?, tipo_uso = ?, " +
                "capacidad_carga = ?, cantidad_ejes = ? " +
                "WHERE patente = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getMarca());
            ps.setString(2, vehiculo.getModelo());
            ps.setInt(3, vehiculo.getAnioFabricacion());
            ps.setDouble(4, vehiculo.getKilometraje());
            ps.setString(5, vehiculo.getEstado());
            ps.setString(6, vehiculo.getPropietario().getRut());
            ps.setString(7, vehiculo.getPropietario().getNombreCompleto());
            ps.setString(8, vehiculo.getPropietario().getTelefono());

            if (vehiculo instanceof Auto auto) {
                ps.setInt(9, auto.getCantidadPuertas());
                ps.setString(10, auto.getCombustible());
                ps.setNull(11, java.sql.Types.INTEGER);
                ps.setNull(12, java.sql.Types.VARCHAR);
                ps.setNull(13, java.sql.Types.DOUBLE);
                ps.setNull(14, java.sql.Types.INTEGER);
            } else if (vehiculo instanceof Motocicleta moto) {
                ps.setNull(9, java.sql.Types.INTEGER);
                ps.setNull(10, java.sql.Types.VARCHAR);
                ps.setInt(11, moto.getCilindrada());
                ps.setString(12, moto.getTipoUso());
                ps.setNull(13, java.sql.Types.DOUBLE);
                ps.setNull(14, java.sql.Types.INTEGER);
            } else if (vehiculo instanceof Camion camion) {
                ps.setNull(9, java.sql.Types.INTEGER);
                ps.setNull(10, java.sql.Types.VARCHAR);
                ps.setNull(11, java.sql.Types.INTEGER);
                ps.setNull(12, java.sql.Types.VARCHAR);
                ps.setDouble(13, camion.getCapacidadCargaToneladas());
                ps.setInt(14, camion.getCantidadEjes());
            }

            ps.setString(15, vehiculo.getPatente());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new TallerException("No se encontró el vehículo con patente " + vehiculo.getPatente() + ".");
            }
        } catch (SQLException e) {
            throw new TallerException("Error al actualizar el vehículo: " + e.getMessage());
        }
    }

    public void eliminar(String patente) throws TallerException {
        if (patente == null || patente.trim().isEmpty()) {
            throw new TallerException("Debe indicar una patente válida para eliminar.");
        }

        String sql = "DELETE FROM vehiculos WHERE patente = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patente.trim().toUpperCase());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new TallerException("No existe un vehículo con la patente " + patente + ".");
            }
        } catch (SQLException e) {
            throw new TallerException("Error al eliminar el vehículo: " + e.getMessage());
        }
    }

    public boolean existePatente(String patente) throws TallerException {
        String sql = "SELECT COUNT(*) FROM vehiculos WHERE patente = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patente.trim().toUpperCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new TallerException("Error al verificar si existe la patente: " + e.getMessage());
        }
        return false;
    }

    private String obtenerTipo(Vehiculo vehiculo) throws TallerException {
        if (vehiculo instanceof Auto) {
            return "AUTO";
        }
        if (vehiculo instanceof Motocicleta) {
            return "MOTOCICLETA";
        }
        if (vehiculo instanceof Camion) {
            return "CAMION";
        }
        throw new TallerException("Tipo de vehículo no reconocido.");
    }

    private Vehiculo mapearVehiculo(ResultSet rs) throws SQLException, TallerException {
        Propietario propietario = new Propietario(
                rs.getString("rut_propietario"),
                rs.getString("nombre_propietario"),
                rs.getString("telefono_propietario")
        );

        String tipo = rs.getString("tipo_vehiculo");
        Vehiculo vehiculo;

        if ("AUTO".equalsIgnoreCase(tipo)) {
            vehiculo = new Auto(
                    rs.getString("patente"),
                    rs.getString("marca"),
                    rs.getString("modelo"),
                    rs.getInt("anio_fabricacion"),
                    rs.getDouble("kilometraje"),
                    propietario,
                    rs.getInt("cantidad_puertas"),
                    rs.getString("combustible")
            );
        } else if ("MOTOCICLETA".equalsIgnoreCase(tipo)) {
            vehiculo = new Motocicleta(
                    rs.getString("patente"),
                    rs.getString("marca"),
                    rs.getString("modelo"),
                    rs.getInt("anio_fabricacion"),
                    rs.getDouble("kilometraje"),
                    propietario,
                    rs.getInt("cilindrada"),
                    rs.getString("tipo_uso")
            );
        } else if ("CAMION".equalsIgnoreCase(tipo)) {
            vehiculo = new Camion(
                    rs.getString("patente"),
                    rs.getString("marca"),
                    rs.getString("modelo"),
                    rs.getInt("anio_fabricacion"),
                    rs.getDouble("kilometraje"),
                    propietario,
                    rs.getDouble("capacidad_carga"),
                    rs.getInt("cantidad_ejes")
            );
        } else {
            throw new TallerException("Tipo de vehículo desconocido en base de datos: " + tipo);
        }

        vehiculo.setEstado(rs.getString("estado"));
        return vehiculo;
    }
}