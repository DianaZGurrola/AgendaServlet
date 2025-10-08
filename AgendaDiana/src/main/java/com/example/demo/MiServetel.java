package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name= "miServelet" , urlPatterns = "/holicrayoli")
public class MiServetel extends HttpServlet {
	
	public MiServetel(){	
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {		
		String nom = req.getParameter("nome");
		String ape = req.getParameter("email");
		String fec = req.getParameter("data");		
		req.setAttribute("nome", nom);
		req.setAttribute("email", ape);
		req.setAttribute("data", fec);		
		RequestDispatcher dispatcher = req.getRequestDispatcher("/holiravioli");
		dispatcher.forward(req, resp);
	}	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
	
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
				+ "\r\n"
				+ "#limpar {\r\n"
				+ "  --glow-color: rgb(255, 176, 176);\r\n"
				+ "  --glow-spread-color: rgba(255, 123, 123, 0.781);\r\n"
				+ "  --enhanced-glow-color: rgb(182, 175, 71);\r\n"
				+ "  --btn-color: rgba(241, 13, 13, 0.508);\r\n"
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
				+ "#limpar::after {\r\n"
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
				+ "#limpar:hover {\r\n"
				+ "  color: var(--btn-color);\r\n"
				+ "  background-color: var(--glow-color);\r\n"
				+ "  box-shadow: 0 0 1em .25em var(--glow-color),\r\n"
				+ "        0 0 4em 2em var(--glow-spread-color),\r\n"
				+ "        inset 0 0 .75em .25em var(--glow-color);\r\n"
				+ "}\r\n"
				+ "\r\n"
				+ "#limpar:active {\r\n"
				+ "  box-shadow: 0 0 0.6em .25em var(--glow-color),\r\n"
				+ "        0 0 2.5em 2em var(--glow-spread-color),\r\n"
				+ "        inset 0 0 .5em .25em var(--glow-color);\r\n"
				+ "}"
				+ "</style>");
		out.println("<h1><center>Agenda</center></h1>");
		out.println("<!-- From DianaZ.io by Diana --> \r\n"
				+ "<form class=\"form\" action=\"/holicrayoli\" method=\"POST\">\r\n"
				+ "<label class=\"lb\" for=\"nome\">Nombre:</label>\r\n"
				+ "      <input name=\"nome\" id=\"nome\" type=\"text\" class=\"infos\" required>\r\n"
				+ "\r\n"
				+ "      <label for=\"email\" class=\"lb\">Apellidos:</label>\r\n"
				+ "      <input name=\"email\" id=\"email\" type=\"text\" class=\"infos\" required>\r\n"
				+ "\r\n"
				+ "      <label for=\"data\" class=\"lb\">Fecha de Nacimiento:</label>\r\n"
				+ "      <input name=\"data\" id=\"data\" type=\"date\" class=\"infos\" required>\r\n"
				+ "\r\n"
				+ "<center>\r\n"
				+ "      <button id=\"send\" type=\"submit\">Enviar</button>\r\n"
				+ "      <button id=\"limpar\" type=\"reset\">Limpiar</button>\r\n"
				+ "</center>\r\n"
				+ "    </form>");
		out.println("</html></body>");
		
	}
	

}