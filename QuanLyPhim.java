import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Movie {
    private String id;
    private String title;
    private String director;
    private LocalDate releaseDate;
    private double rating;

    public Movie(String id, String title, String director, LocalDate releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return "Movie{id=" + id +
                ", title='" + title + '\'' +
                ", director='" + director + '\'' +
                ", releaseDate=" + releaseDate +
                ", rating=" + rating +
                '}';
    }
}

class MovieManager<T extends Movie> {
    private ArrayList<T> movies = new ArrayList<>();

    public void addMovie(T movie) {
        movies.add(movie);
        System.out.println("Phim đã được thêm thành công.");
    }

    public void deleteMovie(String id) {
        T movie = findMovieById(id);

        if (movie == null) {
            System.out.println("Không tìm thấy phim muốn xóa !");
        } else {
            movies.remove(movie);
            System.out.println("Phim đã được xóa thành công.");
        }
    }

    public void updateMovie(String id, T newMovie) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId().equalsIgnoreCase(id)) {
                movies.set(i, newMovie);
                System.out.println("Cập nhật phim thành công !");
                return;
            }
        }

        System.out.println("Không tìm thấy phim với id = " + id);
    }

    public void displayMovies() {
        if (movies.isEmpty()) {
            System.out.println("Danh sách phim đang trống.");
            return;
        }

        System.out.println("Danh sách phim:");
        for (T movie : movies) {
            System.out.println(movie);
        }
    }

    public void searchByTitle(String keyword) {
        boolean found = false;

        for (T movie : movies) {
            if (movie.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(movie);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy phim");
        }
    }

    public void filterByRating(double minRating) {
        boolean found = false;

        System.out.println("Phim có rating lớn hơn " + minRating + ":");

        for (T movie : movies) {
            if (movie.getRating() > minRating) {
                System.out.println(movie);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có phim nào có rating lớn hơn " + minRating);
        }
    }

    public T findMovieById(String id) {
        for (T movie : movies) {
            if (movie.getId().equalsIgnoreCase(id)) {
                return movie;
            }
        }
        return null;
    }
}

public class QuanLyPhim {
    static Scanner scanner = new Scanner(System.in);
    static MovieManager<Movie> movieManager = new MovieManager<>();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        int choice;

        while (true) {
            System.out.println("Chọn chức năng:");
            System.out.println("1. Thêm phim");
            System.out.println("2. Xóa phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim theo rating");
            System.out.println("7. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        addMovie();
                        break;

                    case 2:
                        deleteMovie();
                        break;

                    case 3:
                        updateMovie();
                        break;

                    case 4:
                        movieManager.displayMovies();
                        break;

                    case 5:
                        searchMovie();
                        break;

                    case 6:
                        filterMovieByRating();
                        break;

                    case 7:
                        System.out.println("Kết thúc chương trình.");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Chức năng không hợp lệ.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ.");
                scanner.nextLine();
            }

            System.out.println();
        }
    }

    public static void addMovie() {
        try {
            System.out.print("Nhập ID phim: ");
            String id = scanner.nextLine();

            System.out.print("Nhập tiêu đề phim: ");
            String title = scanner.nextLine();

            System.out.print("Nhập đạo diễn: ");
            String director = scanner.nextLine();

            System.out.print("Nhập ngày phát hành (dd-MM-yyyy): ");
            String dateInput = scanner.nextLine();
            LocalDate releaseDate = LocalDate.parse(dateInput, formatter);

            System.out.print("Nhập rating: ");
            double rating = scanner.nextDouble();
            scanner.nextLine();

            Movie movie = new Movie(id, title, director, releaseDate, rating);
            movieManager.addMovie(movie);

        } catch (DateTimeParseException e) {
            System.out.println("Lỗi: Ngày phát hành không đúng định dạng dd-MM-yyyy.");
        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Rating phải là số.");
            scanner.nextLine();
        }
    }

    public static void deleteMovie() {
        System.out.print("Nhập ID phim cần xóa: ");
        String id = scanner.nextLine();

        movieManager.deleteMovie(id);
    }

    public static void updateMovie() {
        System.out.print("Mời nhập id phim muốn sửa: ");
        String oldId = scanner.nextLine();

        if (movieManager.findMovieById(oldId) == null) {
            System.out.println("Không tìm thấy phim với id = " + oldId);
            return;
        }

        try {
            System.out.print("Nhập ID phim mới: ");
            String newId = scanner.nextLine();

            System.out.print("Nhập tiêu đề phim: ");
            String title = scanner.nextLine();

            System.out.print("Nhập đạo diễn: ");
            String director = scanner.nextLine();

            System.out.print("Nhập ngày phát hành (dd-MM-yyyy): ");
            String dateInput = scanner.nextLine();
            LocalDate releaseDate = LocalDate.parse(dateInput, formatter);

            System.out.print("Nhập rating: ");
            double rating = scanner.nextDouble();
            scanner.nextLine();

            Movie newMovie = new Movie(newId, title, director, releaseDate, rating);
            movieManager.updateMovie(oldId, newMovie);

        } catch (DateTimeParseException e) {
            System.out.println("Lỗi: Ngày phát hành không đúng định dạng dd-MM-yyyy.");
        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Rating phải là số.");
            scanner.nextLine();
        }
    }

    public static void searchMovie() {
        System.out.print("Nhập tiêu đề phim để tìm kiếm: ");
        String keyword = scanner.nextLine();

        movieManager.searchByTitle(keyword);
    }

    public static void filterMovieByRating() {
        try {
            System.out.print("Nhập rating tối thiểu để lọc: ");
            double rating = scanner.nextDouble();
            scanner.nextLine();

            movieManager.filterByRating(rating);

        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Rating phải là số.");
            scanner.nextLine();
        }
    }
}