package Creational.LazyInitialization;

public class Main {
    
    public static void main(String[] args) {

        //create a proxy object for the large report
        ReportProxy proxy = new ReportProxy();
        System.out.println("App started");
        proxy.displayReport(); // Report is created here
        proxy.displayReport(); // Uses existing object
    }
}
