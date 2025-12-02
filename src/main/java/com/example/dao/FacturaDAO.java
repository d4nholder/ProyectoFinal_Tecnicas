package com.example.dao;

import com.example.model.Factura;
import com.example.util.ConexionDB;

import java.sql.*;

public class FacturaDAO {
    
    public int crearFactura(Factura factura) throws SQLException {
        String sql = "INSERT INTO facturas (id_mascota, nombre_cliente, documento_cliente, telefono_cliente, " +
                     "email_cliente, subtotal, iva, total, fecha_venta) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, factura.getIdMascota());
            stmt.setString(2, factura.getNombreCliente());
            stmt.setString(3, factura.getDocumentoCliente());
            stmt.setString(4, factura.getTelefonoCliente());
            stmt.setString(5, factura.getEmailCliente());
            stmt.setBigDecimal(6, factura.getSubtotal());
            stmt.setBigDecimal(7, factura.getIva());
            stmt.setBigDecimal(8, factura.getTotal());
            stmt.setTimestamp(9, Timestamp.valueOf(factura.getFechaVenta()));
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
            return 0;
        }
    }
    
    public Factura obtenerPorId(int id) throws SQLException {
        String sql = "SELECT f.*, m.nombre as nombre_mascota, m.tipo, m.raza, m.precio as precio_mascota " +
                     "FROM facturas f " +
                     "INNER JOIN mascotas m ON f.id_mascota = m.id " +
                     "WHERE f.id = ?";
        
        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToFactura(rs);
                }
            }
        }
        return null;
    }
    
    private Factura mapResultSetToFactura(ResultSet rs) throws SQLException {
        Factura factura = new Factura();
        factura.setId(rs.getInt("id"));
        factura.setIdMascota(rs.getInt("id_mascota"));
        factura.setNombreCliente(rs.getString("nombre_cliente"));
        factura.setDocumentoCliente(rs.getString("documento_cliente"));
        factura.setTelefonoCliente(rs.getString("telefono_cliente"));
        factura.setEmailCliente(rs.getString("email_cliente"));
        factura.setSubtotal(rs.getBigDecimal("subtotal"));
        factura.setIva(rs.getBigDecimal("iva"));
        factura.setTotal(rs.getBigDecimal("total"));
        Timestamp fechaVenta = rs.getTimestamp("fecha_venta");
        if (fechaVenta != null) {
            factura.setFechaVenta(fechaVenta.toLocalDateTime());
        }
        return factura;
    }
}

