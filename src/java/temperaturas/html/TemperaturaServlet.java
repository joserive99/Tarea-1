/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package temperaturas.html;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Jose
 */
@WebServlet("/TemperaturaServlet")
public class TemperaturaServlet extends HttpServlet {

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    double temperatura = Double.parseDouble(request.getParameter("temperatura"));
    int ConverOption = Integer.parseInt(request.getParameter("ConverOption"));
    double result = 0;
              
       
       switch (ConverOption){
           case 1:
               result = (temperatura * 9.0 / 5.0) + 32;
               break;
           case 2:
               result = (temperatura - 32) * 5.0 / 9.0;
               break;
           case 3: 
               result = (int) (temperatura + 273.15);
               break;
           case 4:
                result = (int) (temperatura - 273.15);
               break;
           default:
               result =0;
       };
       response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet TemperaturaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>La Conversion solicitada es "+ result + " grados. </h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
