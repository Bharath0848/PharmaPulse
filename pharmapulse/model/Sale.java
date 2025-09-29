package com.pharmapulse.model;

import java.time.LocalDateTime;

public class Sale {
    private int id;                  
    private int medicineId;
    private String medicineName;     
    private int quantity;            
    private double pricePerUnit;     
    private double totalAmount;
    private LocalDateTime saleDate;  
    private int userId;              

    public Sale() {}

    public Sale(int id, int medicineId, String medicineName, int quantity, 
                double pricePerUnit, LocalDateTime saleDate, int userId) {
        this.id = id;
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.totalAmount = quantity * pricePerUnit;
        this.saleDate = saleDate;
        this.userId = userId;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMedicineId() { return medicineId; }
    public void setMedicineId(int medicineId) { this.medicineId = medicineId; }

    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { 
        this.quantity = quantity; 
        this.totalAmount = this.quantity * this.pricePerUnit; // update total
    }

    public double getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(double pricePerUnit) { 
        this.pricePerUnit = pricePerUnit; 
        this.totalAmount = this.quantity * this.pricePerUnit; // update total
    }

    public double getTotalAmount() { return totalAmount; }

    public LocalDateTime getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDateTime saleDate) { this.saleDate = saleDate; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    @Override
    public String toString() {
        return "Sale{" +
                "id=" + id +
                ", medicineId=" + medicineId +
                ", medicineName='" + medicineName + '\'' +
                ", quantity=" + quantity +
                ", pricePerUnit=" + pricePerUnit +
                ", totalAmount=" + totalAmount +
                ", saleDate=" + saleDate +
                ", userId=" + userId +
                '}';
    }
}
