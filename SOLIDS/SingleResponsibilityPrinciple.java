// import java.io.FileWriter;
// import java.io.IOException;

// public class SingleResponsibilityPrinciple {
//     String title;
//     String content;

//     SingleResponsibilityPrinciple(String title, String content) {
//         this.title = title;
//         this.content = content;
//     }

//     public String generateReport() {
//         return title + "\n" + content;
//     }

//     public void saveToFile(String filename) {
//         try (FileWriter writer = new FileWriter(filename)) {
//             writer.write(generateReport());
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
//     public static void main(String[] args) {
//         SingleResponsibilityPrinciple s=new SingleResponsibilityPrinciple("SOLID", "learningplan");
//         String St=s.generateReport();
//         System.out.println(St);

//     }

// }

// Afer Applying SRP--->
import java.io.FileWriter;
import java.io.IOException;


 class Report{
    String title;
    String content;

    Report(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String generateReport() {
        return title + "\n" + content;
    }
}
class Report_Saver{
        public void saveToFile(Report report,String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(report.generateReport());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
public class SingleResponsibilityPrinciple{
    public static void main(String[] args) {
        Report report= new Report("SOLID", "Learning plan");
        System.out.println(report.generateReport());
        Report_Saver saver= new Report_Saver();
        saver.saveToFile(report, "report.txt");

    }
}