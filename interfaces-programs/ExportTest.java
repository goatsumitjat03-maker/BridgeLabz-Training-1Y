interface Exporter {
    void exportToCSV();
    void exportToPDF();
    default void exportToJSON() {
        System.out.println("Exported to JSON");
    }
}

class Report implements Exporter {
    public void exportToCSV() { System.out.println("Exported to CSV"); }
    public void exportToPDF() { System.out.println("Exported to PDF"); }
}

class ExportTest {
    public static void main(String[] args) {
        Exporter report = new Report();
        report.exportToCSV();
        report.exportToPDF();
        report.exportToJSON();
    }
}