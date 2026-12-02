import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Javaclass48 {
    public static void main(String[] args) {

        System.out.println("Java Class 48. File Operation in Java");
        String project = System.getProperty("user.dir");

        File new_floder = Path.of(project).resolve("public/").toFile();
        String new_move_path = new_floder.getAbsolutePath();
        //Path new_move_path = Path.of(project).resolve("public/");
        File folder = new File(new_move_path);

        if (!folder.exists()) {
            folder.mkdirs();
         // Files.createDirectories(new_move_path);
             System.out.println("Folders created successfully..");
        }

        String file_path = new_move_path+ File.separator +"myfile.txt";
        Path filePath = Path.of(file_path);
        File file = new File(file_path);
        try{
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("File created successfully..");
            }

            FileWriter filewrite = new FileWriter(file_path,true);
            filewrite.write("bidyut\n");
            filewrite.close();

            System.out.println("File write successfully..");

//            String content = Files.readString(filePath);
//            System.out.println("File Content:");
//            System.out.println(content);

//            List<String> content = Files.readAllLines(filePath);
//            for (String line : content) {
//                System.out.println(line);
//            }

//            BufferedReader reader = new BufferedReader(new FileReader(file_path));
//            String line;
//            while ((line = reader.readLine()) != null) {
//                System.out.println(line);
//            }
//            Scanner reader = new Scanner(file);
//            String line;
//            while (reader.hasNextLine()) {
//                line = reader.nextLine();
//                System.out.println(line);
//            }

            file.delete();
            System.out.println("File deleted successfully..");
        } catch (Exception e) {
            System.out.println("failed to create file.."+e.getMessage());
        }
    }
}
