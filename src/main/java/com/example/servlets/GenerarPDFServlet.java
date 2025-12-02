package com.example.servlets;

import com.example.dao.FacturaDAO;
import com.example.dao.MascotaDAO;
import com.example.model.Factura;
import com.example.model.Mascota;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

public class GenerarPDFServlet extends HttpServlet {
    
    private FacturaDAO facturaDAO;
    private MascotaDAO mascotaDAO;
    
    @Override
    public void init() throws ServletException {
        facturaDAO = new FacturaDAO();
        mascotaDAO = new MascotaDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("========================================");
        System.out.println("GenerarPDFServlet: Petición GET recibida");
        
        try {
            String idFacturaStr = request.getParameter("id");
            System.out.println("ID de factura recibido: " + idFacturaStr);
            
            if (idFacturaStr == null || idFacturaStr.trim().isEmpty()) {
                System.out.println("ERROR: ID de factura no proporcionado");
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de factura requerido");
                return;
            }
            
            int idFactura = Integer.parseInt(idFacturaStr);
            System.out.println("Buscando factura con ID: " + idFactura);
            
            Factura factura = facturaDAO.obtenerPorId(idFactura);
            
            if (factura == null) {
                System.out.println("ERROR: Factura no encontrada con ID: " + idFactura);
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Factura no encontrada");
                return;
            }
            
            System.out.println("Factura encontrada. Obteniendo mascota...");
            Mascota mascota = mascotaDAO.obtenerPorId(factura.getIdMascota());
            factura.setMascota(mascota);
            
            if (mascota == null) {
                System.out.println("ADVERTENCIA: Mascota no encontrada para la factura");
            }
            
            // Configurar respuesta para PDF
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "inline; filename=factura_" + idFactura + ".pdf");
            
            System.out.println("Generando PDF...");
            
            // Crear PDF
            PdfWriter writer = new PdfWriter(response.getOutputStream());
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);
            
            // Título
            Paragraph title = new Paragraph("FACTURA DE VENTA")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(20)
                    .setBold();
            document.add(title);
            
            document.add(new Paragraph("\n"));
            
            // Información de la factura
            document.add(new Paragraph("Número de Factura: " + factura.getId()));
            document.add(new Paragraph("Fecha: " + factura.getFechaVenta()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));
            
            document.add(new Paragraph("\n"));
            
            // Información del cliente
            Paragraph clienteTitle = new Paragraph("DATOS DEL CLIENTE")
                    .setBold()
                    .setFontSize(14);
            document.add(clienteTitle);
            document.add(new Paragraph("Nombre: " + factura.getNombreCliente()));
            document.add(new Paragraph("Documento: " + factura.getDocumentoCliente()));
            document.add(new Paragraph("Teléfono: " + factura.getTelefonoCliente()));
            document.add(new Paragraph("Email: " + factura.getEmailCliente()));
            
            document.add(new Paragraph("\n"));
            
            // Información de la mascota
            Paragraph mascotaTitle = new Paragraph("MASCOTA VENDIDA")
                    .setBold()
                    .setFontSize(14);
            document.add(mascotaTitle);
            if (mascota != null) {
                document.add(new Paragraph("Nombre: " + mascota.getNombre()));
                document.add(new Paragraph("Tipo: " + mascota.getTipo()));
                document.add(new Paragraph("Raza: " + mascota.getRaza()));
                document.add(new Paragraph("Género: " + mascota.getGenero()));
                document.add(new Paragraph("Edad: " + mascota.getEdad() + " años"));
                document.add(new Paragraph("Vacunado: " + (mascota.isVacunado() ? "Sí" : "No")));
            }
            
            document.add(new Paragraph("\n"));
            
            // Tabla de totales
            float[] columnWidths = {300f, 200f};
            Table table = new Table(columnWidths);
            
            table.addCell(new Paragraph("Subtotal:").setBold());
            table.addCell(new Paragraph("$" + factura.getSubtotal()));
            
            table.addCell(new Paragraph("IVA (19%):").setBold());
            table.addCell(new Paragraph("$" + factura.getIva()));
            
            table.addCell(new Paragraph("TOTAL:").setBold().setFontSize(14));
            table.addCell(new Paragraph("$" + factura.getTotal()).setBold().setFontSize(14));
            
            document.add(table);
            
            document.add(new Paragraph("\n"));
            document.add(new Paragraph("¡Gracias por su compra!")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setItalic());
            
            document.close();
            
            System.out.println("PDF generado exitosamente");
            
        } catch (NumberFormatException e) {
            System.err.println("ERROR: ID de factura inválido");
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de factura inválido");
        } catch (SQLException e) {
            System.err.println("ERROR SQL al generar PDF: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al obtener datos de la factura: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("ERROR GENERAL al generar PDF: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al generar PDF: " + e.getMessage());
        }
        System.out.println("========================================");
    }
}

