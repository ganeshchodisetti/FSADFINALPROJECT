import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;

public class MavenWrapperDownloader {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.8.1/apache-maven-3.8.1-bin.zip");
        InputStream in = url.openStream();
        FileOutputStream out = new FileOutputStream("maven.zip");
        byte[] buffer = new byte[1024];
        int len;
        while ((len = in.read(buffer)) != -1) {
            out.write(buffer, 0, len);
        }
        in.close();
        out.close();
    }
}
