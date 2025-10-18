class Xample {
    String model;
    int year;

    Xample(String model, int year) {
        this.model = model;
        this.year = year;
    }

    void display() {
        System.out.println("Model: " + model);
        System.out.println("Year of manufacture: " + year);
    }
}

public class Example{
    public static void main(String[] args) {
        Xample yu = new Xample("Toyota", 2004);

        yu.display();
    }
}
