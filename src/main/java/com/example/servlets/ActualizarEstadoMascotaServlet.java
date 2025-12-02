package com.example.servlets;

import com.example.dao.MascotaDAO;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

public class ActualizarEstadoMascotaServlet extends HttpServlet {
    
    private MascotaDAO mascotaDAO;
    
    @Override
    public void init() throws ServletException {
        mascotaDAO = new MascotaDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String estado = request.getParameter("estado");
            
            if (estado == null || (!estado.equals("DISPONIBLE") && !estado.equals("VENDIDA"))) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().print("{\"success\":false,\"error\":\"Estado inválido\"}");
                return;
            }
            
            boolean actualizado = mascotaDAO.actualizarEstado(id, estado);
            
            PrintWriter out = response.getWriter();
            if (actualizado) {
                out.print("{\"success\":true,\"message\":\"Estado actualizado correctamente\"}");
            } else {
                out.print("{\"success\":false,\"error\":\"No se pudo actualizar el estado\"}");
            }
            out.flush();
            
        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().print("{\"success\":false,\"error\":\"Error al actualizar estado\"}");
        }
    }
}

