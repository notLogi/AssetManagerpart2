package com.pluralsight;

public class Vehicle extends Asset{
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer){
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    @Override
    public double getValue(){
        double totalCost;
        if(year >= 0 && year <= 3) totalCost = getOriginalCost() - (getOriginalCost() * 0.03) * getYear();
        else if(year >= 4 && year <= 6) totalCost = getOriginalCost() - (getOriginalCost() * 0.06) * getYear();
        else if(year >= 7 && year <= 10) totalCost = getOriginalCost() - (getOriginalCost() * 0.08) * getYear();
        else totalCost = getOriginalCost() - 1000;
        if(getMakeModel().equalsIgnoreCase("Honda") || getMakeModel().equalsIgnoreCase("Toyota")){
            return totalCost;
        }
        if(getOdometer() > 100000){
            totalCost -= totalCost * 0.25;
        }
        return totalCost;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "makeModel='" + makeModel + '\'' +
                ", year=" + year +
                ", odometer=" + odometer +
                '}';
    }
}
