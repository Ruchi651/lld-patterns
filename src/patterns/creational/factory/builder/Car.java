package patterns.creational.factory.builder;

public class Car {
    private String engine;
    private int wheels;
    private int seats;
    private String color;
    private boolean sunroof;
    private boolean navigationSystem;

    private Car(CarBuilder builder){
        this.engine = builder.engine;
        this.wheels = builder.wheels;
        this.seats = builder.seats;
        this.color = builder.color;
        this.sunroof = builder.sunroof;
        this.navigationSystem = builder.navigationSystem;
    }

    public String getEngine(){
        return engine;
    }

    public int getWheels(){
        return wheels;
    }

    public int getSeats(){
        return seats;
    }

    public String getColor(){
        return color;
    }

    public boolean getSunRoof(){
        return sunroof;
    }

    public boolean getNavigationSystem(){
        return navigationSystem;
    }

    @Override 
    public String toString(){
        return "Car[engine = " + engine + ", wheels = " + wheels + ", seats = "+ seats + ", color = " + color + ", sunroof = " + sunroof + ", navigationSystem = " + navigationSystem + "]";
    }

    public static class CarBuilder {
        private String engine;
        private int wheels;
        private int seats;
        private String color;
        private boolean sunroof;
        private boolean navigationSystem;

        public CarBuilder setEngine(String engine){
            this.engine = engine;
            return this;
        }

        public CarBuilder setWheels(int wheels){
            this.wheels = wheels;
            return this;
        }

        public CarBuilder setSeats(int seats){
            this.seats = seats;
            return this;
        }

        public CarBuilder setColor(String color){
            this.color = color;
            return this;
        }

        public CarBuilder setSunRoof(boolean sunRoof){
            this.sunroof = sunRoof;
            return this;
        }

        public CarBuilder setNavigationSystem(boolean navigationSystem){
            this.navigationSystem = navigationSystem;
            return this;
        }

        public Car build() {
        
            return new Car(this);
        }

    }
}
