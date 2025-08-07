import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class FileCopy {
    public static void main(String args[]) {
        FileInputStream fin = null;
        FileOutputStream fout = null;
        try {
            fin = new FileInputStream("factorial.class.txt");
            fout = new FileOutputStream("Destination.txt");
            int b;
            while ((b = fin.read()) != -1) {
                fout.write(b);
            }
            System.out.println("Copied Successfully");
        } catch (IOException e) {
            System.out.println("Error:" + e.getMessage());
        } finally {
            try {
                if (fin != null)
                    fin.close();
                if (fout != null)
                    fout.close();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}