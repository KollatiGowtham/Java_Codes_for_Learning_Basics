import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.PutObjectRequest;

public class S3FileUpload {
    public static void main(String[] args) {

        AWSCredentials credentials = new BasicAWSCredentials("access_key", "secret_key");

        // Create an S3 client
        AmazonS3 s3Client = new AmazonS3Client(credentials);

        // Specify the bucket name and file path
        String bucketName = "your-bucket-name";
        String filePath = "path/to/your/file.txt";
        String keyName = "file.txt";

        // Upload file to S3
        s3Client.putObject(new PutObjectRequest(bucketName, keyName, new java.io.File(filePath)));

        System.out.println("File uploaded successfully to S3 bucket: " + bucketName);
    }
}
