package com.pharmapulse.model;


import java.time.LocalDate;

public class Medicine {
    private int id;
    private String name;
    private String batchNo;
    private LocalDate expiryDate;
    private double price;
    private int quantity;
    private String barcode;

    public Medicine() {}

    public Medicine(int id, String name, String batchNo, LocalDate expiryDate, double price, int quantity, String barcode) {
        this.id = id;
        this.name = name;
        this.batchNo = batchNo;
        this.expiryDate = expiryDate;
        this.price = price;
        this.quantity = quantity;
        this.barcode = barcode;
    }

    public Medicine(String name, String batchNo, LocalDate expiryDate, double price, int quantity, String barcode) {
        this.name = name;
        this.batchNo = batchNo;
        this.expiryDate = expiryDate;
        this.price = price;
        this.quantity = quantity;
        this.barcode = barcode;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBatchNo() { return batchNo; }
    public void setBatchNo(String batchNo) { this.batchNo = batchNo; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }
}
