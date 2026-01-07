import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {

    public static void saveBill(String text) {
        try {
            FileWriter fw = new FileWriter("Restaurant_Bill.txt");
            fw.write(text);
            fw.close();
            System.out.println("Bill saved to file successfully.");
        } 
        catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}
