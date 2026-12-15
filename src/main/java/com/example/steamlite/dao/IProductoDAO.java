package com.example.steamlite.dao;

import com.example.steamlite.modelo.Desarrollador;
import com.example.steamlite.modelo.ProductoDigital;
import java.sql.SQLException;
import java.util.List;

public interface IProductoDAO {
    boolean insertar(ProductoDigital p) throws SQLException;
    List<ProductoDigital> listarTodos() throws SQLException;
    boolean actualizar(ProductoDigital p) throws SQLException;
    boolean eliminar(String codigo) throws SQLException;
    List<Desarrollador> listarDesarrolladores() throws SQLException;
}