package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "miServelet2", urlPatterns = "/holiravioli")
public class MiServetel2 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String nombrePersona = (String) req.getAttribute("nome");
        String apellidoPersona = (String) req.getAttribute("email");
        String fechaNac = (String) req.getAttribute("data");
        String claveGenerada = generarLaClave(nombrePersona, apellidoPersona, fechaNac);
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<style>/* From Uiverse.io by guilhermeyohan */ \r\n"
                + "form {\r\n"
                + "  background-color: #777777;\r\n"
                + "  font-family: Segoe UI;\r\n"
                + "  border-radius: 10px;\r\n"
                + "  padding: 20px;\r\n"
                + "  width: 300px;\r\n"
                + "  margin: 50px auto;\r\n"
                + "}\r\n"
                + "\r\n"
                + "body {\r\n"
                + "  background-color: #444444;\r\n"
                + "}\r\n"
                + "\r\n"
                + "h1 {\r\n"
                + "  color: white;\r\n"
                + "  font-size: 40px;\r\n"
                + "  font-family: Segoe UI;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".lb {\r\n"
                + "  display: block;\r\n"
                + "  margin-bottom: 10px;\r\n"
                + "  font-size: 15px;\r\n"
                + "  font-weight: bold;\r\n"
                + "}\r\n"
                + "\r\n"
                + ".infos[type=\"text\"], input[type=\"email\"], input[type=\"date\"] {\r\n"
                + "  width: 100%;\r\n"
                + "  padding: 10px;\r\n"
                + "  font-size: 16px;\r\n"
                + "  border-radius: 5px;\r\n"
                + "  border: none;\r\n"
                + "  margin-bottom: 20px;\r\n"
                + "  background-color: #444444;\r\n"
                + "  color: white;\r\n"
                + "}\r\n"
                + "\r\n"
                + "#send {\r\n"
                + "  --glow-color: rgb(176, 255, 189);\r\n"
                + "  --glow-spread-color: rgba(123, 255, 160, 0.781);\r\n"
                + "  --enhanced-glow-color: rgb(182, 175, 71);\r\n"
                + "  --btn-color: rgba(13, 241, 21, 0.508);\r\n"
                + "  border: .25em solid var(--glow-color);\r\n"
                + "  padding: 1em 2em;\r\n"
                + "  color: var(--glow-color);\r\n"
                + "  font-size: 14px;\r\n"
                + "  font-weight: bold;\r\n"
                + "  background-color: var(--btn-color);\r\n"
                + "  border-radius: 1em;\r\n"
                + "  outline: none;\r\n"
                + "  box-shadow: 0 0 1em .25em var(--glow-color),\r\n"
                + "        0 0 4em 1em var(--glow-spread-color),\r\n"
                + "        inset 0 0 .05em .25em var(--glow-color);\r\n"
                + "  text-shadow: 0 0 .5em var(--glow-color);\r\n"
                + "  position: relative;\r\n"
                + "  transition: all 0.3s;\r\n"
                + "}\r\n"
                + "\r\n"
                + "#send::after {\r\n"
                + "  pointer-events: none;\r\n"
                + "  content: \"\";\r\n"
                + "  position: absolute;\r\n"
                + "  top: 120%;\r\n"
                + "  left: 0;\r\n"
                + "  height: 100%;\r\n"
                + "  width: 100%;\r\n"
                + "  background-color: var(--glow-spread-color);\r\n"
                + "  filter: blur(2em);\r\n"
                + "  opacity: .7;\r\n"
                + "  transform: perspective(1.5em) rotateX(35deg) scale(1, .6);\r\n"
                + "}\r\n"
                + "\r\n"
                + "#send:hover {\r\n"
                + "  color: var(--btn-color);\r\n"
                + "  background-color: var(--glow-color);\r\n"
                + "  box-shadow: 0 0 1em .25em var(--glow-color),\r\n"
                + "        0 0 4em 2em var(--glow-spread-color),\r\n"
                + "        inset 0 0 .75em .25em var(--glow-color);\r\n"
                + "}\r\n"
                + "\r\n"
                + "#send:active {\r\n"
                + "  box-shadow: 0 0 0.6em .25em var(--glow-color),\r\n"
                + "        0 0 2.5em 2em var(--glow-spread-color),\r\n"
                + "        inset 0 0 .5em .25em var(--glow-color);\r\n"
                + "}\r\n"
                + ".info-dato {\r\n"
                + "  color: white;\r\n"
                + "  text-align: center;\r\n"
                + "  font-size: 18px;\r\n"
                + "  margin: 15px 0;\r\n"
                + "}\r\n"
                + ".contenedor-clave {\r\n"
                + "  background-color: #444444;\r\n"
                + "  padding: 25px;\r\n"
                + "  margin: 25px 0;\r\n"
                + "  border-radius: 8px;\r\n"
                + "  text-align: center;\r\n"
                + "}\r\n"
                + ".etiqueta-clave {\r\n"
                + "  color: #999999;\r\n"
                + "  font-size: 14px;\r\n"
                + "  margin-bottom: 12px;\r\n"
                + "}\r\n"
                + ".codigo-clave {\r\n"
                + "  color: rgb(176, 255, 189);\r\n"
                + "  font-size: 36px;\r\n"
                + "  font-weight: bold;\r\n"
                + "  letter-spacing: 5px;\r\n"
                + "  text-shadow: 0 0 10px rgba(123, 255, 160, 0.5);\r\n"
                + "}</style>");

        out.println("<h1><center>Resultado</center></h1>");
        out.println("<form class=\"form\">");
        out.println("<div class=\"info-dato\"><strong>Nombre:</strong> " + nombrePersona + "</div>");
        out.println("<div class=\"info-dato\"><strong>Apellidos:</strong> " + apellidoPersona + "</div>");
        out.println("<div class=\"info-dato\"><strong>Fecha de Nacimiento:</strong> " + fechaNac + "</div>");
        out.println("<div class=\"contenedor-clave\">");
        out.println("<div class=\"etiqueta-clave\">Clave generada:</div>");
        out.println("<div class=\"codigo-clave\">" + claveGenerada + "</div>");
        out.println("</div>");
        out.println("<center>");
        out.println("<a href=\"/holicrayoli\"><button id=\"send\" type=\"button\">Regresar</button></a>");
        out.println("</center>");
        out.println("</form>");
        out.println("</body></html>");
    }
    private String generarLaClave(String nom, String ape, String fec) {
        String primerParte = nom.substring(0, 2).toUpperCase();
        String segundaParte = ape.substring(0, 1).toUpperCase();    
        String[] partesFecha = fec.split("-");
        String añoCorto = partesFecha[0].substring(2);
        String mesNumero = partesFecha[1];
        String diaNumero = partesFecha[2];      
        return primerParte + segundaParte + añoCorto + mesNumero + diaNumero;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("</html></body>");
    }
}