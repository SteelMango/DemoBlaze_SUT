import javax.imageio.IIOException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    public String getBASEURL() {
        Properties prop = new Properties();

        try (InputStream in = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            prop.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);
        }

        return prop.getProperty("BASEURL");
    }








}
