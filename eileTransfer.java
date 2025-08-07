import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
public class eileTransfer {
    public static void main(String[] args){
        FileInputStream in = null;
        FileOutputStream out = null;
        try{
            in = new FileInputStream("source.txt");
            out = new FileOutputStream("Destination.txt");
            int c;
            while((c=in.read())!=-1){
                out.write(c);
            }
            System.out.println("Copied");
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        finally{
            try {
                if(in!=null)
                in.close();
                if(out!=null)
                out.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

}