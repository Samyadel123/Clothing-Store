import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface Repository<T> {
    void add(T item);
    void remove(UUID id) throws ItemNotFoundException;
    T findById(UUID id) throws ItemNotFoundException;
    List<T> getAll();
}
