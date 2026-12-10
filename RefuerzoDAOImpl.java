package cl.duoc.barcelona.dao;

import cl.duoc.barcelona.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RefuerzoDAOImpl implements IRefuerzoDAO {

    @Override
    public boolean insertar(Refuerzo r) throws Exception {
        String sql = "INSERT INTO refuerzo (codigo_registro, nombre, costo_base, prioridad, estado, tipo_refuerzo, codigo_ventana, posicion, edad, area, cantidad_unidades, especialidad, anios_experiencia) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, r.getCodigo());
            ps.setString(2, r.getNombre());
            ps.setDouble(3, r.getCostoBase());
            ps.setString(4, r.getPrioridad());
            ps.setString(5, r.getEstado());
            ps.setString(6, r.getTipoRefuerzo());
            ps.setString(7, r.getVentanaMercado().getCodigoVentana());

            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.INTEGER);
            ps.setNull(10, Types.VARCHAR);
            ps.setNull(11, Types.INTEGER);
            ps.setNull(12, Types.VARCHAR);
            ps.setNull(13, Types.INTEGER);

            if (r instanceof Fichaje f) {
                ps.setString(8, f.getPosicion());
                ps.setInt(9, f.getEdad());
            } else if (r instanceof EquipamientoBiomedico e) {
                ps.setString(10, e.getArea());
                ps.setInt(11, e.getCantidadUnidades());
            } else if (r instanceof EspecialistaTecnico esp) {
                ps.setString(12, esp.getEspecialidad());
                ps.setInt(13, esp.getAniosExperiencia());
            }

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Refuerzo> listarTodos() throws Exception {
        List<Refuerzo> lista = new ArrayList<>();
        String sql = "SELECT r.*, v.temporada, v.fase, v.presupuesto_maximo FROM refuerzo r JOIN ventana_mercado v ON r.codigo_ventana = v.codigo_ventana";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                VentanaMercado v = new VentanaMercado(
                        rs.getString("codigo_ventana"),
                        rs.getString("temporada"),
                        rs.getString("fase"),
                        rs.getDouble("presupuesto_maximo")
                );
                String tipo = rs.getString("tipo_refuerzo");

                if ("Fichaje".equals(tipo)) {
                    lista.add(new Fichaje(
                            rs.getString("codigo_registro"),
                            rs.getString("nombre"),
                            rs.getDouble("costo_base"),
                            rs.getString("prioridad"),
                            rs.getString("estado"),
                            v,
                            rs.getString("posicion"),
                            rs.getInt("edad")
                    ));
                } else if ("Equipamiento Biomédico".equals(tipo)) {
                    lista.add(new EquipamientoBiomedico(
                            rs.getString("codigo_registro"),
                            rs.getString("nombre"),
                            rs.getDouble("costo_base"),
                            rs.getString("prioridad"),
                            rs.getString("estado"),
                            v,
                            rs.getString("area"),
                            rs.getInt("cantidad_unidades")
                    ));
                } else if ("Especialista Técnico".equals(tipo)) {
                    lista.add(new EspecialistaTecnico(
                            rs.getString("codigo_registro"),
                            rs.getString("nombre"),
                            rs.getDouble("costo_base"),
                            rs.getString("prioridad"),
                            rs.getString("estado"),
                            v,
                            rs.getString("especialidad"),
                            rs.getInt("anios_experiencia")
                    ));
                }
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(Refuerzo r) throws Exception {
        String sql = "UPDATE refuerzo SET nombre=?, costo_base=?, prioridad=?, estado=?, codigo_ventana=?, posicion=?, edad=?, area=?, cantidad_unidades=?, especialidad=?, anios_experiencia=? WHERE codigo_registro=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setDouble(2, r.getCostoBase());
            ps.setString(3, r.getPrioridad());
            ps.setString(4, r.getEstado());
            ps.setString(5, r.getVentanaMercado().getCodigoVentana());

            ps.setNull(6, Types.VARCHAR);
            ps.setNull(7, Types.INTEGER);
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.INTEGER);
            ps.setNull(10, Types.VARCHAR);
            ps.setNull(11, Types.INTEGER);

            if (r instanceof Fichaje f) {
                ps.setString(6, f.getPosicion());
                ps.setInt(7, f.getEdad());
            } else if (r instanceof EquipamientoBiomedico e) {
                ps.setString(8, e.getArea());
                ps.setInt(9, e.getCantidadUnidades());
            } else if (r instanceof EspecialistaTecnico esp) {
                ps.setString(10, esp.getEspecialidad());
                ps.setInt(11, esp.getAniosExperiencia());
            }

            ps.setString(12, r.getCodigo());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(String codigo) throws Exception {
        String sql = "DELETE FROM refuerzo WHERE codigo_registro=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<VentanaMercado> listarVentanas() throws Exception {
        List<VentanaMercado> ventanas = new ArrayList<>();
        String sql = "SELECT * FROM ventana_mercado";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ventanas.add(new VentanaMercado(
                        rs.getString("codigo_ventana"),
                        rs.getString("temporada"),
                        rs.getString("fase"),
                        rs.getDouble("presupuesto_maximo")
                ));
            }
        }
        return ventanas;
    }
}
