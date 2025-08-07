import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Create a socket to connect to the server
            Socket socket = new Socket("localhost", 4000);
            // Read the image file from disk
            File file = new File("image.jpg");
            FileInputStream fis = new FileInputStream(file);
            byte[] imageData = new byte[(int) file.length()];
            fis.read(imageData);
            fis.close();
            // Send the image data to the server
            OutputStream os = socket.getOutputStream();
            DataOutputStream dos = new DataOutputStream(os);
            dos.writeInt(imageData.length);
            dos.write(imageData, 0, imageData.length);
            dos.flush();
            System.out.println("Image sent to server.");
            // Close the output stream and socket
            dos.close();
            os.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}