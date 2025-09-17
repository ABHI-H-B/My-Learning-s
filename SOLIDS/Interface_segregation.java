interface Printer {
   void  print();
}

interface Scanner {
    void scan();
}

interface Fax {
    void fax();
}
class BasicPrinter implements Printer {
    public void print() {
        System.out.println("Printing document...");
    }
}
class MultiFunctionPrinter implements Printer, Scanner, Fax {
    public void print() {
        System.out.println("Printing document...");
    }

    public void scan() {
        System.out.println("Scanning document...");
    }

    public void fax() {
        System.out.println("Faxing document...");
    }
}

public class Interface_segregation {
        public static void main(String[] args) {
        Printer printer = new BasicPrinter();
        printer.print();

        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.print();
        mfp.scan();
        mfp.fax();
    }
}
