package modulos;

import java.sql.*;

import db.DBConnection;

public class Pedido {


    public void insertar(String numeroDocumento, String ruc, String fechaEmision, String moneda) throws Exception {

        if (!clienteExiste(ruc)) {
            throw new SQLException("El cliente con RUC " + ruc + " no existe.");
        }

        String query = "{CALL sp_pedido_insert(?, ?, ?, ?)}"; 

        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, numeroDocumento);
            cs.setString(2, ruc);
            cs.setString(3, fechaEmision);
            cs.setString(4, moneda);

            cs.execute();
        }
    }


    private boolean clienteExiste(String ruc) throws Exception {
        String sql = "SELECT 1 FROM Cliente WHERE RUC = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ruc);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); 
            }
        }
    }


    public void agregarDetalle(String numeroDocumento, String codigoProducto, int cantidad) throws Exception {

        if (!productoExiste(codigoProducto)) {
            throw new SQLException("El producto con código " + codigoProducto + " no existe.");
        }


        if (cantidad <= 0) {
            throw new SQLException("La cantidad debe ser mayor que 0.");
        }

        String query = "{CALL sp_detalle_pedido_insert(?, ?, ?)}"; 

        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, numeroDocumento);
            cs.setString(2, codigoProducto);
            cs.setInt(3, cantidad);

            cs.execute();
        }
    }


    private boolean productoExiste(String codigoProducto) throws Exception {
        String sql = "SELECT 1 FROM Producto WHERE Codigo = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, codigoProducto);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }


    public double calcularTotal(String numeroDocumento) throws Exception {
        String query = "{? = CALL fn_total_pedido(?)}"; 
        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(2, numeroDocumento);
            cs.registerOutParameter(1, Types.DECIMAL);

            cs.execute();

            return cs.getDouble(1);
        }
    }


    public void listarPedidos() throws Exception {
        String sql = "SELECT NumeroDocumento, FechaEmision, RUC, Moneda FROM Pedido";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n-- PEDIDOS --");
            while (rs.next()) {
                System.out.printf("Número de documento: %s | Fecha: %s | Cliente: %s | Moneda: %s%n",
                        rs.getString("NumeroDocumento"),
                        rs.getDate("FechaEmision"),
                        rs.getString("RUC"),
                        rs.getString("Moneda"));
            }
        }
    }
}
