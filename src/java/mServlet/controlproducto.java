/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mServlet;

import com.google.gson.Gson;
import dao.NProducto;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Producto;
import modelo.ProductoSKU;

/**
 *
 * @author diego
 */
@WebServlet(name = "controlproducto", urlPatterns = {"/controlproducto"})
public class controlproducto extends HttpServlet {

   NProducto obj=new NProducto();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        int op=Integer.parseInt(request.getParameter("opc"));
        if(op==1)listado(request, response);
        if(op==2)agrega(request, response);
        if(op==3)filtra(request,response);
        if(op==4)consulta(request,response);
        if(op==5)modifica(request,response);
        if(op==6)listasku(request,response);
        if(op==7)consultaSKU(request,response);
        if(op==8)cambiagarantia(request,response);
        if(op==9)listado(request, response);
        
    }
    
    protected void listado(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
            String cod=request.getParameter("cod");
            //almacenar temporalmente la lista de alumno y llamar a la pagAlumno
            //le ponemos cualquier palabra "dato"
            request.setAttribute("dato", obj.lisProductoxcate(cod));
            String pag="/listaProducto.jsp";
            request.getRequestDispatcher(pag).forward(request, response);         
    }
    
  
    protected void agrega(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Producto p= new Producto();
        p.setBarrapro(request.getParameter("nroba"));
        p.setNomproducto(request.getParameter("nompro"));
        p.setIdprove(request.getParameter("cbprove"));
        p.setIdcat(request.getParameter("cbcate"));
        p.setIdmarca(request.getParameter("cbmar"));
        p.setIdprove(request.getParameter("cbprove"));      
        p.setCostoi(Double.parseDouble(request.getParameter("costoi")));
        p.setPsigv(Double.parseDouble(request.getParameter("presinigv")));
        p.setEstadopro(request.getParameter("estado"));
        obj.adicion(p);
            
            String pag="/listaproducto.jsp";
            request.getRequestDispatcher(pag).forward(request, response);         
    }
    
    
    protected void filtra(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       String cod=request.getParameter("consulta");        
        PrintWriter out = response.getWriter();
      Gson gs=new Gson();
        //Lo imprime en el json
     out.println(gs.toJson(obj.filtra(cod)));     
    }
    
    
    protected void modifica(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         Producto p=new Producto();
        p.setCodpro(request.getParameter("codp"));
        p.setBarrapro(request.getParameter("barra"));
        p.setNomproducto(request.getParameter("nomp"));
        p.setIdprove(request.getParameter("cbprove"));
        p.setIdmarca(request.getParameter("cbma"));      
        p.setCostoi(Double.parseDouble(request.getParameter("costoi")));      
        p.setPsigv(Double.parseDouble(request.getParameter("presinigv")));
        p.setEstadopro(request.getParameter("estado"));
        obj.modifica(p);
        
        String pag="/listaproducto.jsp";
        request.getRequestDispatcher(pag).forward(request,response);
        }
    
    protected void cambiagarantia(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ProductoSKU ps=new ProductoSKU();
        ps.setSkupro(request.getParameter("codp"));
        ps.setEstado(request.getParameter("estado")); 
        ps.setDetallepro(request.getParameter("detalle")); 
        obj.modificagarantia(ps);
        
        String pag="/listaGarantia.jsp";
        request.getRequestDispatcher(pag).forward(request,response);
        }

    
    protected void consulta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {     
        String idpro=(request.getParameter("cod"));
        Producto p=obj.consulta(idpro);
        //reenviar el dato encontrado a la pagina editar
        request.setAttribute("dato", p);
        String pag="/pagEditaProducto.jsp";
        request.getRequestDispatcher(pag).forward(request,response);
    }
    
    
    protected void consultaSKU(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {     
        String idpro=(request.getParameter("cod"));
        ProductoSKU psk=obj.consultaGarantia(idpro);
        //reenviar el dato encontrado a la pagina editar
        request.setAttribute("dato", psk);
        String pag="/pagEnvioGarantia.jsp";
        request.getRequestDispatcher(pag).forward(request,response);
    }
    
 
    
    protected void listasku(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
            String cod=request.getParameter("cod");
            //almacenar temporalmente la lista de alumno y llamar a la pagAlumno
            //le ponemos cualquier palabra "dato"
            request.setAttribute("dato", obj.lisSKU(cod));
            String pag="/productoSKU.jsp";
            request.getRequestDispatcher(pag).forward(request, response);         
    }
    
    
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
