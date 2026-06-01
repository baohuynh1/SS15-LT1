import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
class MovieManager<T extends Movie> {
    private ArrayList<T> list = new ArrayList<>();

    // ── CRUD ──────────────────────────────────

    public void add(T movie) {
        list.add(movie);
    }

    public boolean remove(int id) {
        return list.removeIf(m -> m.getId() == id);
    }

    /** Trả về phim theo id, null nếu không tìm thấy */
    public T findById(int id) {
        for (T m : list)
            if (m.getId() == id) return m;
        return null;
    }

    public ArrayList<T> getAll() {
        return list;
    }

    // ── Tìm kiếm theo tên (không phân biệt hoa/thường, tìm chuỗi con) ──

    public List<T> searchByTitle(String keyword) {
        List<T> result = new ArrayList<>();
        for (T m : list)
            if (m.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                result.add(m);
        return result;
    }

    // ── Lọc theo rating tối thiểu ──────────────

    public List<T> filterByRating(double minRating) {
        List<T> result = new ArrayList<>();
        for (T m : list)
            if (m.getRating() >= minRating)
                result.add(m);
        return result;
    }

    // ── Kiểm tra id đã tồn tại chưa ────────────

    public boolean idExists(int id) {
        return findById(id) != null;
    }

    // ── Thống kê ────────────────────────────────

    public double averageRating() {
        if (list.isEmpty()) return 0;
        double sum = 0;
        for (T m : list) sum += m.getRating();
        return sum / list.size();
    }

    public T topRated() {
        if (list.isEmpty()) return null;
        T best = list.get(0);
        for (T m : list)
            if (m.getRating() > best.getRating()) best = m;
        return best;
    }
}

