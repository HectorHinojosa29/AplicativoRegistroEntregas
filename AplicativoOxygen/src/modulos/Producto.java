package modulos;

import java.sql.*;

import db.DBConnection;

public class Producto {

    // Método para insertar un nuevo producto
    public void insertar(String cod, String unidad, String desc, double precio) throws Exception {
        // Verificar que el precio sea válido (mayor a 0)
        if (precio <= 0) {
            throw new Exception("El precio debe ser mayor que 0.");
        }

        String query = "{CALL sp_producto_insert(?, ?, ?, ?)}"; // Procedimiento para insertar producto

        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, cod);
            cs.setString(2, unidad);
            cs.setString(3, desc);
            cs.setDouble(4, precio);

            cs.execute();
        }
    }

    // Método para actualizar un producto
    public void actualizar(String cod, String unidad, String desc, double precio) throws Exception {
        // Verificar que el precio sea válido (mayor a 0)
        if (precio <= 0) {
            throw new Exception("El precio debe ser mayor que 0.");
        }

        String query = "{CALL sp_producto_update(?, ?, ?, ?)}"; // Procedimiento para actualizar producto

        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, cod);
            cs.setString(2, unidad);
            cs.setString(3, desc);
            cs.setDouble(4, precio);

            cs.executeUpdate();
        }
    }

    // Método para eliminar un producto
    public void eliminar(String cod) throws Exception {
        String query = "{CALL sp_producto_delete(?)}"; // Procedimiento para eliminar producto

        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, cod);
            cs.executeUpdate();
        }
    }

    // Método para listar todos los productos
    public void listar() throws Exception {
        String sql = "SELECT Codigo, Unidad, Descripcion, PrecioUnitario FROM Producto";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n-- PRODUCTOS --");
            while (rs.next()) {
                System.out.printf("Código: %s | Unidad: %s | Descripción: %s | Precio: %.2f%n",
                        rs.getString("Codigo"),
                        rs.getString("Unidad"),
                        rs.getString("Descripcion"),
                        rs.getDouble("PrecioUnitario"));
            }
        }
    }

    // Método para buscar un producto por su código
    public void buscarPorCodigo(String cod) throws Exception {
        String sql = "SELECT Codigo, Unidad, Descripcion, PrecioUnitario FROM Producto WHERE Codigo = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cod);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n-- PRODUCTO --");
                    System.out.printf("Código: %s%nUnidad: %s%nDescripción: %s%nPrecio: %.2f%n",
                            rs.getString("Codigo"),
                            rs.getString("Unidad"),
                            rs.getString("Descripcion"),
                            rs.getDouble("PrecioUnitario"));
                } else {
                    System.out.println("No se encontró producto con ese código.");
                }
            }
        }
    }

    public boolean existe(String cod) throws Exception{
  	  String sql ="SELECT 1 FROM Producto WHERE Codigo=?";
  	  try(Connection cn = DBConnection.getConnection();
  		  PreparedStatement ps = cn.prepareStatement(sql)){
  		 ps.setString(1,cod);
  		 try(ResultSet rs=ps.executeQuery()){
  			 return rs.next();
  		 }
  			  
  	  }	  
  }

}



