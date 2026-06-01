import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
public class Main {

    static MovieManager<Movie> manager = new MovieManager<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        // Dữ liệu mẫu
        manager.add(new Movie(nextId++, "Inception",             "Christopher Nolan", LocalDate.of(2010, 7, 16),  8.8));
        manager.add(new Movie(nextId++, "Interstellar",          "Christopher Nolan", LocalDate.of(2014, 11, 7),  8.6));
        manager.add(new Movie(nextId++, "The Dark Knight",       "Christopher Nolan", LocalDate.of(2008, 7, 18),  9.0));
        manager.add(new Movie(nextId++, "Parasite",              "Bong Joon-ho",      LocalDate.of(2019, 5, 30),  8.5));
        manager.add(new Movie(nextId++, "Avengers: Endgame",     "Russo Brothers",    LocalDate.of(2019, 4, 26),  8.4));

        int choice;
        do {
            printMenu();
            choice = readInt("Nhập lựa chọn: ");
            System.out.println();
            switch (choice) {
                case 1 -> addMovie();
                case 2 -> deleteMovie();
                case 3 -> showAll();
                case 4 -> editMovie();
                case 5 -> searchByTitle();
                case 6 -> filterByRating();
                case 7 -> showStats();
                case 0 -> System.out.println("Thoát chương trình. Tạm biệt!");
                default -> System.out.println("⚠ Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);

        sc.close();
    }

    // ── MENU ──────────────────────────────────
    static void printMenu() {
        System.out.println("\n╔═══════════════════════════════════╗");
        System.out.println("║       🎬  QUẢN LÝ PHIM 🎬          ║");
        System.out.println("╠═══════════════════════════════════╣");
        System.out.println("║  1. Thêm phim mới                 ║");
        System.out.println("║  2. Xóa phim                      ║");
        System.out.println("║  3. Hiển thị danh sách            ║");
        System.out.println("║  4. Sửa phim                      ║");
        System.out.println("║  5. Tìm kiếm theo tên             ║");
        System.out.println("║  6. Lọc theo rating               ║");
        System.out.println("║  7. Thống kê                      ║");
        System.out.println("║  0. Thoát                         ║");
        System.out.println("╚═══════════════════════════════════╝");
    }

    // ── 1. THÊM PHIM ──────────────────────────
    static void addMovie() {
        System.out.println("=== THÊM PHIM MỚI ===");

        System.out.print("Tên phim : ");
        String title = sc.nextLine().trim();

        System.out.print("Đạo diễn : ");
        String director = sc.nextLine().trim();

        LocalDate releaseDate = readDate("Ngày phát hành (yyyy-MM-dd): ");
        if (releaseDate == null) return;

        double rating = readRating("Rating (0.0 – 10.0): ");
        if (rating < 0) return;

        Movie m = new Movie(nextId++, title, director, releaseDate, rating);
        manager.add(m);
        System.out.println("✔ Đã thêm phim [ID=" + m.getId() + "] " + title);
    }

    // ── 2. XÓA PHIM ───────────────────────────
    static void deleteMovie() {
        System.out.println("=== XÓA PHIM ===");
        showAll();
        if (manager.getAll().isEmpty()) return;

        int id = readInt("Nhập ID phim cần xóa: ");
        Movie found = manager.findById(id);
        if (found == null) {
            System.out.println("✘ Không tìm thấy phim với ID = " + id);
            return;
        }

        System.out.printf("Xác nhận xóa \"%s\"? (y/n): ", found.getTitle());
        String confirm = sc.nextLine().trim();
        if (confirm.equalsIgnoreCase("y")) {
            manager.remove(id);
            System.out.println("✔ Đã xóa: " + found.getTitle());
        } else {
            System.out.println("Hủy thao tác.");
        }
    }

    // ── 3. HIỂN THỊ ───────────────────────────
    static void showAll() {
        System.out.println("=== DANH SÁCH PHIM ===");
        if (manager.getAll().isEmpty()) {
            System.out.println("Chưa có phim nào.");
            return;
        }
        printHeader();
        for (Movie m : manager.getAll())
            System.out.println(m.toShortString());
        printDivider();
        System.out.println("Tổng: " + manager.getAll().size() + " phim");
    }

    // ── 4. SỬA PHIM ───────────────────────────
    static void editMovie() {
        System.out.println("=== SỬA THÔNG TIN PHIM ===");
        int id = readInt("Nhập ID phim cần sửa: ");
        Movie m = manager.findById(id);
        if (m == null) {
            System.out.println("✘ Không tìm thấy phim với ID = " + id);
            return;
        }

        System.out.println("Thông tin hiện tại:");
        System.out.println(m);
        System.out.println("(Nhấn Enter để giữ nguyên giá trị cũ)");

        System.out.printf("Tên phim [%s]: ", m.getTitle());
        String newTitle = sc.nextLine().trim();
        if (!newTitle.isEmpty()) m.setTitle(newTitle);

        System.out.printf("Đạo diễn [%s]: ", m.getDirector());
        String newDir = sc.nextLine().trim();
        if (!newDir.isEmpty()) m.setDirector(newDir);

        System.out.printf("Ngày phát hành [%s] (yyyy-MM-dd, Enter bỏ qua): ", m.getReleaseDate());
        String dateInput = sc.nextLine().trim();
        if (!dateInput.isEmpty()) {
            try {
                m.setReleaseDate(LocalDate.parse(dateInput));
            } catch (DateTimeParseException e) {
                System.out.println("⚠ Định dạng ngày không hợp lệ. Giữ nguyên ngày cũ.");
            }
        }

        System.out.printf("Rating [%.1f] (Enter bỏ qua): ", m.getRating());
        String ratingInput = sc.nextLine().trim();
        if (!ratingInput.isEmpty()) {
            try {
                double newRating = Double.parseDouble(ratingInput);
                if (newRating < 0 || newRating > 10)
                    System.out.println("⚠ Rating phải từ 0–10. Giữ nguyên.");
                else
                    m.setRating(newRating);
            } catch (NumberFormatException e) {
                System.out.println("⚠ Rating không hợp lệ. Giữ nguyên.");
            }
        }

        System.out.println("✔ Đã cập nhật phim [ID=" + id + "]");
        System.out.println(m);
    }

    // ── 5. TÌM KIẾM THEO TÊN ─────────────────
    static void searchByTitle() {
        System.out.println("=== TÌM KIẾM THEO TÊN ===");
        System.out.print("Nhập từ khóa: ");
        String keyword = sc.nextLine().trim();

        List<Movie> results = manager.searchByTitle(keyword);
        if (results.isEmpty()) {
            System.out.println("✘ Không tìm thấy phim nào với từ khóa: \"" + keyword + "\"");
            return;
        }

        System.out.printf("Tìm thấy %d phim:%n", results.size());
        printHeader();
        for (Movie m : results) System.out.println(m.toShortString());
        printDivider();
    }

    // ── 6. LỌC THEO RATING ────────────────────
    static void filterByRating() {
        System.out.println("=== LỌC THEO RATING ===");
        double minRating = readRating("Nhập rating tối thiểu (0.0 – 10.0): ");
        if (minRating < 0) return;

        List<Movie> results = manager.filterByRating(minRating);
        if (results.isEmpty()) {
            System.out.printf("✘ Không có phim nào có rating ≥ %.1f%n", minRating);
            return;
        }

        System.out.printf("Phim có rating ≥ %.1f (%d kết quả):%n", minRating, results.size());
        printHeader();
        for (Movie m : results) System.out.println(m.toShortString());
        printDivider();
    }

    // ── 7. THỐNG KÊ ───────────────────────────
    static void showStats() {
        System.out.println("=== THỐNG KÊ ===");
        if (manager.getAll().isEmpty()) { System.out.println("Chưa có phim nào."); return; }

        System.out.println("─".repeat(60));
        System.out.printf("  Tổng số phim       : %d%n", manager.getAll().size());
        System.out.printf("  Rating trung bình  : %.2f / 10.0%n", manager.averageRating());
        Movie top = manager.topRated();
        if (top != null)
            System.out.printf("  Phim hay nhất      : %s (%.1f ⭐)%n",
                    top.getTitle(), top.getRating());
        System.out.println("─".repeat(60));
    }

    // ── UTILITIES ─────────────────────────────

    /** Đọc ngày với try/catch DateTimeParseException */
    static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("⚠ Lỗi: Định dạng ngày không hợp lệ. Vui lòng nhập yyyy-MM-dd (VD: 2024-05-20).");
                System.out.print("Thử lại hay bỏ qua? (r = thử lại / q = bỏ qua): ");
                String opt = sc.nextLine().trim();
                if (opt.equalsIgnoreCase("q")) return null;
            }
        }
    }

    /** Đọc rating với try/catch NumberFormatException */
    static double readRating(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                double val = Double.parseDouble(input);
                if (val < 0 || val > 10)
                    System.out.println("⚠ Lỗi: Rating phải trong khoảng 0.0 – 10.0.");
                else
                    return val;
            } catch (NumberFormatException e) {
                System.out.println("⚠ Lỗi: Vui lòng nhập số thực (VD: 8.5).");
                System.out.print("Thử lại hay bỏ qua? (r = thử lại / q = bỏ qua): ");
                String opt = sc.nextLine().trim();
                if (opt.equalsIgnoreCase("q")) return -1;
            }
        }
    }

    /** Đọc số nguyên, bắt NumberFormatException */
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠ Lỗi: Vui lòng nhập số nguyên.");
            }
        }
    }

    static void printHeader() {
        System.out.println("─".repeat(90));
        System.out.printf("%-4s | %-30s | %-20s | %-12s | %s%n",
                "ID", "Tên phim", "Đạo diễn", "Phát hành", "Rating");
        System.out.println("─".repeat(90));
    }

    static void printDivider() {
        System.out.println("─".repeat(90));
    }
}