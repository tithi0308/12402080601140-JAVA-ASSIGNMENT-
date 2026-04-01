import java.io.File;

public class ass2que6 {

    public static void main(String[] args) {

        File directory = new File(".");

        File[] files = directory.listFiles();

        System.out.println("Files in the directory:");

        if (files != null) {
            for (File file : files) {
                System.out.println(file.getName());
            }
        } else {
            System.out.println("Directory not found.");
        }
    }
}