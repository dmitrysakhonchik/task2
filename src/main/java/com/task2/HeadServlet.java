package com.task2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/head")
public class HeadServlet extends HttpServlet {

    // include() preserves the original method, so this fragment must also handle POST.
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws IOException {
        var title = (String) request.getAttribute("pageTitle");
        var out = response.getWriter();

        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>" + FormServlet.escapeHtml(title) + "</title>");
        out.println("<style>body { font-family: Arial, sans-serif; }</style>");
        out.println("</head>");
    }
}
