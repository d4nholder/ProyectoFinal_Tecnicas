package com.example.servlets;

import com.example.dao.FacturaDAO;
import com.example.dao.MascotaDAO;
import com.example.model.Factura;
import com.example.model.Mascota;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class FacturacionServlet extends HttpServlet {
    
    private FacturaDAO facturaDAO;
    private MascotaDAO mascotaDAO;
    
    @Override
    public void init() throws ServletException {
        facturaDAO = new FacturaDAO();
        mascotaDAO = new MascotaDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("========================================");
        System.out.println("FacturacionServlet: Petición POST recibida");
        
        try {
            // Obtener parámetros
            String idMascotaStr = request.getParameter("idMascota");
            String nombreCliente = request.getParameter("nombreCliente");
            String documentoCliente = request.getParameter("documentoCliente");
            String telefonoCliente = request.getParameter("telefonoCliente");
            String emailCliente = request.getParameter("emailCliente");
            
            System.out.println("Parámetros recibidos:");
            System.out.println("  - idMascota: " + idMascotaStr);
            System.out.println("  - nombreCliente: " + nombreCliente);
            System.out.println("  - documentoCliente: " + documentoCliente);
            System.out.println("  - telefonoCliente: " + telefonoCliente);
            System.out.println("  - emailCliente: " + emailCliente);
            
            if (idMascotaStr == null || idMascotaStr.trim().isEmpty()) {
                System.out.println("ERROR: idMascota es nulo o vacío");
                response.sendRedirect(request.getContextPath() + "/Ventas.html?error=id_mascota_requerido");
                return;
            }
            
            int idMascota = Integer.parseInt(idMascotaStr);
            
            // Validar campos requeridos
            if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
                System.out.println("ERROR: nombreCliente es requerido");
                response.sendRedirect(request.getContextPath() + "/Ventas.html?error=nombre_requerido");
                return;
            }
            
            // Obtener la mascota
            System.out.println("Buscando mascota con ID: " + idMascota);
            Mascota mascota = mascotaDAO.obtenerPorId(idMascota);
            
            if (mascota == null) {
                System.out.println("ERROR: Mascota no encontrada con ID: " + idMascota);
                response.sendRedirect(request.getContextPath() + "/Ventas.html?error=mascota_no_encontrada");
                return;
            }
            
            System.out.println("Mascota encontrada: " + mascota.getNombre() + " - Estado: " + mascota.getEstado());
            
            if (!"DISPONIBLE".equals(mascota.getEstado())) {
                System.out.println("ERROR: Mascota no disponible. Estado actual: " + mascota.getEstado());
                response.sendRedirect(request.getContextPath() + "/Ventas.html?error=mascota_no_disponible");
                return;
            }
            
            // Crear factura
            System.out.println("Creando factura...");
            Factura factura = new Factura(idMascota, nombreCliente.trim(), documentoCliente != null ? documentoCliente.trim() : "", 
                                         telefonoCliente != null ? telefonoCliente.trim() : "", 
                                         emailCliente != null ? emailCliente.trim() : "", 
                                         mascota.getPrecio());
            
            System.out.println("Factura creada - Subtotal: " + factura.getSubtotal() + ", IVA: " + factura.getIva() + ", Total: " + factura.getTotal());
            
            int idFactura = facturaDAO.crearFactura(factura);
            System.out.println("ID de factura creada: " + idFactura);
            
            if (idFactura > 0) {
                // Actualizar estado de la mascota a VENDIDA
                System.out.println("Actualizando estado de mascota a VENDIDA...");
                boolean actualizado = mascotaDAO.actualizarEstado(idMascota, "VENDIDA");
                System.out.println("Estado actualizado: " + actualizado);
                
                // Redirigir a página de generación de PDF
                String redirectUrl = request.getContextPath() + "/generar-pdf?id=" + idFactura;
                System.out.println("Redirigiendo a: " + redirectUrl);
                response.sendRedirect(redirectUrl);
            } else {
                System.out.println("ERROR: No se pudo crear la factura (idFactura = 0)");
                response.sendRedirect(request.getContextPath() + "/Ventas.html?error=error_facturacion");
            }
            
        } catch (NumberFormatException e) {
            System.err.println("ERROR: Error al parsear idMascota");
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/Ventas.html?error=id_invalido");
        } catch (SQLException e) {
            System.err.println("ERROR SQL en facturación: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/Ventas.html?error=error_bd");
        } catch (Exception e) {
            System.err.println("ERROR GENERAL en facturación: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/Ventas.html?error=error_servidor");
        }
        System.out.println("========================================");
    }
}

