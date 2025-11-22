package modulos;

import java.sql.*;
import db.DBConnection;

public class Entrega {

    public void insertar(String numeroEntrega, String numeroDocumento, String fecha, String tipoPago, String nombreReceptor, String firma) throws Exception {
        if (!pedidoExiste(numeroDocumento)) {
            throw new SQLException("El pedido con número de documento " + numeroDocumento + " no existe.");
        }

        String query = "{CALL sp_entrega_insert(?, ?, ?, ?, ?, ?)}"; 

        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, numeroEntrega);
            cs.setString(2, numeroDocumento);  
            cs.setString(3, fecha);
            cs.setString(4, tipoPago);
            cs.setString(5, nombreReceptor);
            cs.setString(6, firma);

            cs.execute();
        }
    }

    private boolean pedidoExiste(String numeroDocumento) throws Exception {
        String sql = "SELECT 1 FROM Pedido WHERE NumeroDocumento = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, numeroDocumento);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); 
            }
        }
    }

    public void agregarDetalle(String numeroEntrega, String codigoProducto, int cantidad) throws Exception {
        if (!productoEnPedido(numeroEntrega, codigoProducto)) {
            throw new SQLException("El producto con código " + codigoProducto + " no está en el pedido.");
        }

        
        if (cantidad <= 0) {
            throw new SQLException("La cantidad debe ser mayor que 0.");
        }

        String query = "{CALL sp_detalle_entrega_insert(?, ?, ?)}"; 
        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, numeroEntrega);
            cs.setString(2, codigoProducto);
            cs.setInt(3, cantidad);

            cs.execute();
        }
    }

    private boolean productoEnPedido(String numeroEntrega, String codigoProducto) throws Exception {
        String sql = "SELECT 1 FROM Detalle_Pedido dp " +
                     "JOIN Pedido p ON p.NumeroDocumento = dp.NumeroDocumento " +
                     "WHERE p.NumeroDocumento = ? AND dp.Codigo = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, numeroEntrega);
            ps.setString(2, codigoProducto);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); 
            }
        }
    }

    public void listarEntregas() throws Exception {
        String sql = "SELECT NumeroEntrega, NumeroDocumento, Fecha, TipoPago, NombreReceptor, Firma FROM Entrega";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n-- ENTREGAS --");
            while (rs.next()) {
                System.out.printf("Número de entrega: %s | Pedido: %s | Fecha: %s | Receptor: %s | Firma: %s%n",
                        rs.getString("NumeroEntrega"),
                        rs.getString("NumeroDocumento"),
                        rs.getDate("Fecha"),
                        rs.getString("NombreReceptor"),
                        rs.getString("Firma"));
            }
        }
    }

    public void buscarPorNumeroEntrega(String numeroEntrega) throws Exception {
        String sql = "SELECT NumeroEntrega, NumeroDocumento, Fecha, TipoPago, NombreReceptor, Firma FROM Entrega WHERE NumeroEntrega = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, numeroEntrega);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n-- ENTREGA --");
                    System.out.printf("Número de entrega: %s%nPedido: %s%nFecha: %s%nTipo de pago: %s%nReceptor: %s%nFirma: %s%n",
                            rs.getString("NumeroEntrega"),
                            rs.getString("NumeroDocumento"),
                            rs.getDate("Fecha"),
                            rs.getString("TipoPago"),
                            rs.getString("NombreReceptor"),
                            rs.getString("Firma"));
                } else {
                    System.out.println("No se encontró entrega con ese número.");
                }
            }
        }
    }
}

