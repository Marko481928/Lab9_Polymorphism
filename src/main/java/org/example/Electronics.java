package org.example;

public class Electronics extends Product
{
    private int warrantyMonths;

    public Electronics(String name, double price, int warrantyMonth) {
        super(name, price);
        this.warrantyMonths = warrantyMonth;
    }

    public int getWarrantyMonths()
    {
        return warrantyMonths;
    }

    @Override
    public double calculatePrice() {
        return getPrice() * 0.95;
    }

    @Override
    public String toString()
    {
        return super.toString() + " | Warranty Duration: " + getWarrantyMonths();
    }
}
