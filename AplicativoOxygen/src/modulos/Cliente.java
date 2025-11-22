package modulos;

import java.sql.*;
import java.util.regex.Pattern;

import db.DBConnection;

public class Cliente {

    private static final Pattern EMAIL_RE = Pattern.compile("^\\S+@\\S+\\.\\S+$");

    public void insertar(String ruc, String razon, String dir, String tel, String correo) throws Exception {
        // Validar que el correo tenga un formato correcto
        if (!EMAIL_RE.matcher(correo).matches()) {
            throw new Exception("Correo inválido.");
        }
        
        // Verificar que el RUC sea único en la base de datos
        if (rucExiste(ruc)) {
            throw new Exception("El RUC ya está registrado.");
        }

        String query = "{CALL sp_cliente_insert(?, ?, ?, ?, ?)}"; 
        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, ruc);
            cs.setString(2, razon);
            cs.setString(3, dir);
            cs.setString(4, tel);
            cs.setString(5, correo);

            cs.execute();
        }
    }


    private boolean rucExiste(String ruc) throws Exception {
        String sql = "SELECT 1 FROM Cliente WHERE RUC = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ruc);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); 
            }
        }
    }


    public void actualizar(String ruc, String razon, String dir, String tel, String correo) throws Exception {
        if (!EMAIL_RE.matcher(correo).matches()) {
            throw new Exception("Correo inválido.");
        }

        String query = "{CALL sp_cliente_update(?, ?, ?, ?, ?)}"; 

        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, ruc);
            cs.setString(2, razon);
            cs.setString(3, dir);
            cs.setString(4, tel);
            cs.setString(5, correo);

            cs.executeUpdate();
        }
    }


    public void eliminar(String ruc) throws Exception {
        String query = "{CALL sp_cliente_delete(?)}";

        try (Connection cn = DBConnection.getConnection();
             CallableStatement cs = cn.prepareCall(query)) {
            cs.setString(1, ruc);
            cs.executeUpdate();
        }
    }
    


	public boolean existe(String ruc) throws Exception{
		  String sql ="SELECT 1 FROM Cliente WHERE RUC=?";
		  try(Connection cn = DBConnection.getConnection();
			  PreparedStatement ps = cn.prepareStatement(sql)){
			 ps.setString(1,ruc);
			 try(ResultSet rs=ps.executeQuery()){
				 return rs.next();
			 }
				  
		  }	  
	  }

    public void listar() throws Exception {
        String sql = "SELECT RUC, RazonSocial, Direccion, Telefono, Correo FROM Cliente";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n-- CLIENTES --");
            while (rs.next()) {
                System.out.printf("RUC: %s | Razon Social: %s | Dirección: %s | Teléfono: %s | Correo: %s%n",
                        rs.getString("RUC"),
                        rs.getString("RazonSocial"),
                        rs.getString("Direccion"),
                        rs.getString("Telefono"),
                        rs.getString("Correo"));
            }
        }
    }

    public void buscarPorRuc(String ruc) throws Exception {
        String sql = "SELECT RUC, RazonSocial, Direccion, Telefono, Correo FROM Cliente WHERE RUC = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ruc);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n-- CLIENTE --");
                    System.out.printf("RUC: %s%nRazon Social: %s%nDireccion: %s%nTelefono: %s%nCorreo: %s%n",
                            rs.getString("RUC"),
                            rs.getString("RazonSocial"),
                            rs.getString("Direccion"),
                            rs.getString("Telefono"),
                            rs.getString("Correo"));
                } else {
                    System.out.println("No se encontró cliente con ese RUC");
                }
            }
        }
    }
}
  












