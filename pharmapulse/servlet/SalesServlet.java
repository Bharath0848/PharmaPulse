package com.pharmapulse.servlet;

import com.pharmapulse.model.*;

import com.pharmapulse.service.MedicineService;
import com.pharmapulse.service.SaleService;
import com.pharmapulse.util.PDFGenerator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/SalesServlet")
public class SalesServlet extends HttpServlet {
    private MedicineService medicineService = new MedicineService();
    private SaleService saleService = new SaleService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        String barcode = request.getParameter("barcode");
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        Medicine med = medicineService.getMedicineByBarcode(barcode);
        if (med == null || med.getQuantity() < quantity) {
            response.sendRedirect("sales.html?error=insufficient");
            return;
        }

        double totalPrice = med.getPrice() * quantity;

        // Record sale
        Sale sale = new Sale(med.getId(), user.getId(), quantity, totalPrice);
        saleService.recordSale(sale);

        // Update medicine stock
        med.setQuantity(med.getQuantity() - quantity);
        medicineService.updateMedicine(med);

        // Generate PDF bill
        String pdfPath = getServletContext().getRealPath("/bills/sale_" + sale.getId() + ".pdf");
        try {
            PDFGenerator.generateBillPDF(sale, med, user, pdfPath);
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("dashboard.html?msg=sale_success");
    }
}
