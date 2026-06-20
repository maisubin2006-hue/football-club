package fileio;
import java.util.List;

/**
 *
 * @author SUBIN
 */
public interface IFileReadWrite<T> {
    void saveToFile(List<T> list);
    List<T> loadFromFile();
}
