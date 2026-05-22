import java.io.File;

public class UkuranFile {
    public static void main(String[] args) {
        var file = new File("test.txt");
        if (file.exists()) {
            double sizeKB = file.length() / 1024.0;
            double sizeMB = sizeKB / 1024.0;
            if (sizeKB < 1024) {
                System.out.printf("Ukuran file: %.2f KB\n", sizeKB);
            } else {
                System.out.printf("Ukuran file: %.2f MB\n", sizeMB);
            }
        } else {
            System.out.println("File tidak ada");
        }
    }
}