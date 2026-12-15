package com.example.steamlite.repository;

import com.example.steamlite.dao.IProductoDAO;
import com.example.steamlite.dao.ProductoDAOImpl;
import com.example.steamlite.modelo.Desarrollador;
import com.example.steamlite.modelo.ProductoDigital;

import java.sql.SQLException;
import java.util.List;

public class ProductoRepository {

    private final IProductoDAO productoDAO;

    public ProductoRepository() {
        this.productoDAO = new ProductoDAOImpl();
    }

    public List<ProductoDigital> obtenerTodos() throws SQLException {
        return productoDAO.listarTodos();
    }

    public boolean guardar(ProductoDigital producto) throws SQLException {
        return productoDAO.insertar(producto);
    }

    public boolean modificar(ProductoDigital producto) throws SQLException {
        return productoDAO.actualizar(producto);
    }

    public boolean borrar(String codigo) throws SQLException {
        return productoDAO.eliminar(codigo);
    }

    public List<Desarrollador> obtenerDesarrolladores() throws SQLException {
        return productoDAO.listarDesarrolladores();
    }
}