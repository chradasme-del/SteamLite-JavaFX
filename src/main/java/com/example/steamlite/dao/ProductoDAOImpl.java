package com.example.steamlite.dao;

import com.example.steamlite.conexion.ConexionBD;
import com.example.steamlite.modelo.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements IProductoDAO {

    @Override
    public boolean insertar(ProductoDigital p) throws SQLException {
        String sql = "INSERT INTO productos_digitales (codigo, tipo, nombre, precio_base, estado, codigo_estudio, genero, peso_gb, juego_base, tipo_contenido) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getNombre());
            ps.setDouble(4, p.getPrecioBase());
            ps.setString(5, p.getEstado());
            ps.setString(6, p.getDesarrollador().getCodigoEstudio());

            if (p instanceof Juego) {
                Juego j = (Juego) p;
                ps.setString(7, j.getGenero());
                ps.setDouble(8, j.getPesoGB());
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
            } else if (p instanceof DLC) {
                DLC d = (DLC) p;
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.DECIMAL);
                ps.setString(9, d.getJuegoBase());
                ps.setString(10, d.getTipoContenido());
            }
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<ProductoDigital> listarTodos() throws SQLException {
        List<ProductoDigital> lista = new ArrayList<>();
        String sql = "SELECT p.*, d.nombre_estudio, d.pais FROM productos_digitales p JOIN desarrolladores d ON p.codigo_estudio = d.codigo_estudio";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Desarrollador dev = new Desarrollador(
                        rs.getString("codigo_estudio"),
                        rs.getString("nombre_estudio"),
                        rs.getString("pais")
                );
                String tipo = rs.getString("tipo");
                if ("JUEGO".equals(tipo)) {
                    lista.add(new Juego(
                            rs.getString("codigo"), rs.getString("nombre"),
                            rs.getDouble("precio_base"), rs.getString("estado"),
                            dev, rs.getString("genero"), rs.getDouble("peso_gb")
                    ));
                } else if ("DLC".equals(tipo)) {
                    lista.add(new DLC(
                            rs.getString("codigo"), rs.getString("nombre"),
                            rs.getDouble("precio_base"), rs.getString("estado"),
                            dev, rs.getString("juego_base"), rs.getString("tipo_contenido")
                    ));
                }
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(ProductoDigital p) throws SQLException {
        String sql = "UPDATE productos_digitales SET nombre=?, precio_base=?, estado=?, codigo_estudio=?, genero=?, peso_gb=?, juego_base=?, tipo_contenido=? WHERE codigo=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecioBase());
            ps.setString(3, p.getEstado());
            ps.setString(4, p.getDesarrollador().getCodigoEstudio());

            if (p instanceof Juego) {
                Juego j = (Juego) p;
                ps.setString(5, j.getGenero());
                ps.setDouble(6, j.getPesoGB());
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.VARCHAR);
            } else if (p instanceof DLC) {
                DLC d = (DLC) p;
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.DECIMAL);
                ps.setString(7, d.getJuegoBase());
                ps.setString(8, d.getTipoContenido());
            }
            ps.setString(9, p.getCodigo());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM productos_digitales WHERE codigo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Desarrollador> listarDesarrolladores() throws SQLException {
        List<Desarrollador> lista = new ArrayList<>();
        String sql = "SELECT * FROM desarrolladores";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Desarrollador(
                        rs.getString("codigo_estudio"),
                        rs.getString("nombre_estudio"),
                        rs.getString("pais")
                ));
            }
        }
        return lista;
    }
}