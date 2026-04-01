package Creational.LazyInitialization;

public class ReportProxy {

    /* Stores the real object but starts as null. */
    private LargeReport report;
    
    /*This is the proxy method:
        Checks if report exists.
        If not, creates it (report = new LargeReport();).
        Calls report.display() on the real object.

        Purpose:
        Only create LargeReport when needed.
        Avoid expensive initialization if never used. */
    void displayReport() {
        if (report == null) {
            report = new LargeReport();
        }
        report.display();
    }
    
}
