import java.io.File;

public class HapusDirektori {
    public static void main(String[] args) {
        File folder = new File("C:\\Users\\Lenovo\\OneDrive\\Documents\\PEMROGRAMAN LANJUT\\PRAKTIKUM\\MODUL 10\\Tes");
        System.out.println(folder.exists());
        System.out.println(folder.getAbsolutePath());
        if (folder.exists() && folder.isDirectory()) {
            File[] daftarFile = folder.listFiles();
            if (daftarFile != null) {
                for (File file : daftarFile) {
                    if (file.delete()) {
                        System.out.println(file.getName() + " berhasil dihapus");
                    } else {
                        System.out.println(file.getName() + " gagal dihapus");
                    }
                }
            }
            if (folder.delete()) {
                System.out.println("Direktori berhasil dihapus");
            } else {
                System.out.println("Direktori gagal dihapus");
            }
        } else {
            System.out.println("Direktori tidak ditemukan");
        }
    }
}