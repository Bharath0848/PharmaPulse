package com.pharmapulse.servlet;


import com.pharmapulse.model.Medicine;
import com.pharmapulse.service.MedicineService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ReportServlet")
public class ReportServlet extends HttpServlet {
    private MedicineService medicineService = new MedicineService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Medicine> lowStock = medicineService.getLowStock(10);
        List<Medicine> expired = medicineService.getExpiredMedicines();

        request.setAttribute("lowStock", lowStock);
        request.setAttribute("expired", expired);

        request.getRequestDispatcher("reports.jsp").forward(request, response);
    }
}
