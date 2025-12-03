public class Temperature {
    private double temp;


    public Temperature(double tm, char unit) {
        switch (unit) {
            case 'C' -> this.temp = tm;
            case 'F' -> this.temp = 5./9*(tm - 32);
            case 'K' -> this.temp = tm - 273.15;
        }
    }

    public double getInC() {
        return temp;
    }

    public double getInF() {
        return 9./5*temp + 32;
    }

    public double getInK() {
        return temp + 273.15;
    }
}
