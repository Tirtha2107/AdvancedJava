
import java.io.Serializable;
import java.util.*;

class Repository<T> implements Serializable {

    private Map<Integer, T> items = new LinkedHashMap<>();

    void add(int id, T item) {
        items.put(id, item);
    }

    void remove(int id) {
        items.remove(id);
    }

    T findById(int id) {
        return items.get(id);
    }

    Collection<T> getAll() {
        return items.values();
    }
}
