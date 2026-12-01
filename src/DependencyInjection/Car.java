package DependencyInjection;

public class Car {
    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public Car(String modelName, Engine engine) {
        this.modelName = modelName;
        this.engine = engine;
    }

    private String modelName;
    private Engine engine;

}
