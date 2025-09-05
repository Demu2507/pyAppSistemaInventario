package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import dao.NProducto;
import modelo.ProductoSKU;

public final class listaGarantia_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>JSP Page</title>\n");
      out.write("    </head>\n");
      out.write("    \n");
      out.write("     <style>\n");
      out.write("           body{     \n");
      out.write("            \n");
      out.write("       background: url(img/fondopa.jpg)no-repeat center center fixed ;\n");
      out.write("       background-size: cover;\n");
      out.write("           } \n");
      out.write("           </style>\n");
      out.write("    <body>\n");
      out.write("          ");
NProducto ob=new NProducto();
        
        
      out.write("\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "nav.jsp", out, false);
      out.write("\n");
      out.write("         <center>\n");
      out.write("        <div class=\"col-md-9\">\n");
      out.write("            <br>\n");
      out.write("            <h1 style=\"padding-left: auto;\n");
      out.write("            text-indent: 70px;\">Productos En Garantía</h1>\n");
      out.write("            <br>\n");
      out.write("           \n");
      out.write("        <table id=\"tablapo\" class=\"table table-hover table-bordered\" style=\" background-color: white; font-size: 13px; text-align: justify\">\n");
      out.write("            \n");
      out.write("            <thead class=\"table-dark\" style=\"border-radius: 10px;\">\n");
      out.write("                <tr id=\"trcab\"><th>SKU<th>Producto<th>Estado<th>DetallePro<th>Editar</tr>\n");
      out.write("            \n");
      out.write("            </thead> \n");
      out.write("            \n");
      out.write("            ");

                for(ProductoSKU r:ob.lisGarantia()){
                    out.print("<tr><td>"+r.getSkupro()+"<td>"+r.getNompro()+"<td>"+r.getEstado()+"<td>"+r.getDetallepro()+"<td>");
               
      out.write("\n");
      out.write("               \n");
      out.write("                <a href=\"controlproducto?opc=4&cod=");
      out.print(r.getSkupro());
      out.write("\"><img src=\"img/editpro.png\" height=\"58\"width=\"57\" class=\"center-block\"></a>\n");
      out.write("               \n");
      out.write("              \n");
      out.write("               ");

                }
                
      out.write("\n");
      out.write("        </table>\n");
      out.write("        </center>\n");
      out.write("    </body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
