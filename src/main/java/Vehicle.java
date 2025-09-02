public class Vehicle {
    private String Manufacturer;
    private String Model;
    private  int YearOfManufacture;

    public Vehicle(String manufacturer, String model, int yearOfManufacture) {
        Manufacturer = manufacturer;
        Model = model;
        YearOfManufacture = yearOfManufacture;
    }

    public String getManufacturer() {
        return Manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        Manufacturer = manufacturer;
    }

    public String getModel() {
        return Model;
    }

    public void setModel(String model) {
        Model = model;
    }

    public int getYearOfManufacture() {
        return YearOfManufacture;
    }

    public void setYearOfManufacture(int yearOfManufacture) {
        YearOfManufacture = yearOfManufacture;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "Manufacturer='" + Manufacturer + '\'' +
                ", Model='" + Model + '\'' +
                ", YearOfManufacture=" + YearOfManufacture +
                '}';
    }
}
