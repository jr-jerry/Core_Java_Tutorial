package DependencyInjection;

public class Engine {
    private String fuelType;

    public int getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(int enginePower) {
        this.enginePower = enginePower;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    private int enginePower;

    public Engine(String fuelType, int enginePower) {
        this.fuelType = fuelType;
        this.enginePower = enginePower;
    }


}
