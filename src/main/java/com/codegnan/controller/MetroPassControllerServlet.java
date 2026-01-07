package com.codegnan.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.codegnan.dto.MetroPass;
import com.codegnan.service.MetroPassService;
import com.codegnan.service.MetroPassServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("*.do")
public class MetroPassControllerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    MetroPassService service = new MetroPassServiceImpl();

    /* ===================== LIST ===================== */
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        String uri = req.getRequestURI();
        res.setContentType("text/html");

        if (uri.endsWith("list.do")) {

            List<MetroPass> list = service.getAllPasses();
            PrintWriter out = res.getWriter();

            out.println("<html><head><title>Metro Pass List</title>");
            out.println("<style>");
            out.println("body{font-family:Segoe UI;background:#e3f2fd;}");
            out.println("table{border-collapse:collapse;width:80%;margin:auto;}");
            out.println("th,td{padding:12px;text-align:center;}");
            out.println("th{background:#0f4c81;color:white;}");
            out.println("tr:nth-child(even){background:#f1f5f9;}");
            out.println("</style></head><body>");

            out.println("<h2 style='text-align:center;color:#0f4c81;'>Metro Pass List</h2>");
            out.println("<table border='1'>");
            out.println("<tr><th>ID</th><th>Name</th><th>Type</th><th>Amount</th></tr>");

            for (MetroPass p : list) {
                out.println("<tr>");
                out.println("<td>" + p.getPassId() + "</td>");
                out.println("<td>" + p.getPassengerName() + "</td>");
                out.println("<td>" + p.getPassType() + "</td>");
                out.println("<td>₹" + p.getAmount() + "</td>");
                out.println("</tr>");
            }

            out.println("</table></body></html>");
        }
    }

    /* ===================== ADD | SEARCH | UPDATE | DELETE ===================== */
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        String uri = req.getRequestURI();
        res.setContentType("text/html");

        /* ---------- ADD ---------- */
        if (uri.endsWith("add.do")) {

            MetroPass p = new MetroPass(
                    Integer.parseInt(req.getParameter("passId")),
                    req.getParameter("name"),
                    req.getParameter("type"),
                    Double.parseDouble(req.getParameter("amount"))
            );

            redirect(service.addPass(p), req, res);
        }

        /* ---------- SEARCH ---------- */
        else if (uri.endsWith("search.do")) {

            MetroPass p = service.getPass(
                    Integer.parseInt(req.getParameter("passId")));

            if (p == null) {
                req.getRequestDispatcher("notexisted.html").forward(req, res);
            } else {
                PrintWriter out = res.getWriter();

                out.println("<html><head><title>Metro Pass Found</title>");
                out.println("<style>");
                out.println("body{background:linear-gradient(135deg,#0f4c81,#1cb5e0);height:100vh;display:flex;justify-content:center;align-items:center;font-family:Segoe UI;}");
                out.println(".card{background:white;padding:35px;width:420px;border-radius:15px;box-shadow:0 25px 45px rgba(0,0,0,0.3);}");
                out.println("h2{text-align:center;color:#0f4c81;}");
                out.println(".row{margin:12px 0;font-size:16px;}");
                out.println(".label{font-weight:bold;}");
                out.println("</style></head><body>");

                out.println("<div class='card'>");
                out.println("<h2>Metro Pass Found</h2>");

                out.println("<div class='row'><span class='label'>🆔 Pass ID:</span> "
                        + p.getPassId() + "</div>");
                out.println("<div class='row'><span class='label'>👤 Name:</span> "
                        + p.getPassengerName() + "</div>");
                out.println("<div class='row'><span class='label'>🎟️ Type:</span> "
                        + p.getPassType() + "</div>");
                out.println("<div class='row'><span class='label'>💰 Amount:</span> ₹"
                        + p.getAmount() + "</div>");

                out.println("</div></body></html>");
            }
        }

        /* ---------- UPDATE ---------- */
        else if (uri.endsWith("update.do")) {

            MetroPass p = new MetroPass(
                    Integer.parseInt(req.getParameter("passId")),
                    req.getParameter("name"),
                    req.getParameter("type"),
                    Double.parseDouble(req.getParameter("amount"))
            );

            redirect(service.updatePass(p), req, res);
        }

        /* ---------- DELETE ---------- */
        else if (uri.endsWith("delete.do")) {

            redirect(service.deletePass(
                    Integer.parseInt(req.getParameter("passId"))), req, res);
        }
    }

    /* ===================== REDIRECT ===================== */
    private void redirect(String status,
                          HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        switch (status) {
            case "success":
                req.getRequestDispatcher("success.html").forward(req, res);
                break;
            case "existed":
                req.getRequestDispatcher("existed.html").forward(req, res);
                break;
            default:
                req.getRequestDispatcher("failure.html").forward(req, res);
        }
    }
}
