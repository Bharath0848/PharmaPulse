package com.pharmapulse.servlet;


import com.pharmapulse.*;
import com.pharmapulse.service.MedicineService;
import com.pharmapulse.util.BarcodeGenerator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/AddMedicineServlet")
public class AddMedicineServlet extends HttpServlet {
    private MedicineService medicineService = new MedicineService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String batchNo = request.getParameter("batchNo");
        LocalDate expiryDate = LocalDate.parse(request.getParameter("expiryDate"));
        double price = Double.parseDouble(request.getParameter("price"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        String barcode = request.getParameter("barcode");

        // Generate barcode image
        String barcodePath = getServletContext().getRealPath("/barcodes/" + barcode + ".png");
        try {
            File dir = new File(getServletContext().getRealPath("/barcodes/"));
            if (!dir.exists()) dir.mkdirs();
            BarcodeGenerator.generateBarcode(barcode, barcodePath);
        } catch (Exception e) {
            e.printStackTrace();
        }

        Medicine medicine = new Medicine(name, batchNo, expiryDate, price, quantity, barcode);
        boolean success = medicineService.addMedicine(medicine);

        if (success) {
            response.sendRedirect("dashboard.html?msg=medicine_added");
        } else {
            response.sendRedirect("add_medicine.html?error=fail");
        }
    }
}

