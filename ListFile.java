import java.io.File;

public class ListFile {
    public static void main(String[] args) {
        var folder = new File(".");
        var daftarFile = folder.listFiles();
        if (daftarFile != null) {
            for (var file : daftarFile) {
                System.out.println(file.getName());
            }
        } else {
            System.out.println("Folder kosong");
        }
    }
}