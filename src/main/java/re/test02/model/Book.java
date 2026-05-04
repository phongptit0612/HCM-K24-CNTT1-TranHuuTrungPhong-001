package re.test02.model;

import jakarta.validation.constraints.*;

public class Book {
    private Long id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 5, max = 200, message = "Tiêu đề phải từ 5 đến 200 ký tự")
    private String title;

    @NotBlank(message = "Tác giả không được để trống")
    @Size(min = 3, max = 100, message = "Tác giả phải từ 3 đến 100 ký tự")
    private String author;

    @NotBlank(message = "Thể loại không được để trống")
    @Pattern(regexp = "^(Khoa học|Tiểu thuyết|Lịch sử|Thiếu nhi)$", message = "Chỉ nhận: Khoa học, Tiểu thuyết, Lịch sử, Thiếu nhi")
    private String genre;

    @NotNull(message = "Năm xuất bản không được để trống")
    @Min(value = 1900, message = "Năm xuất bản phải từ năm 1900 trở đi")
    private Integer year;

    @NotNull(message = "Số trang không được để trống")
    @Min(value = 20, message = "Số trang tối thiểu là 20")
    @Max(value = 2000, message = "Số trang tối đa là 2000")
    private Integer pages;

    @Size(max = 100, message = "Nhà xuất bản không được vượt quá 100 ký tự")
    private String publisher;

    public Book() {}

    public Book(Long id, String title, String author, String genre, Integer year, Integer pages, String publisher) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
        this.pages = pages;
        this.publisher = publisher;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getYear() {
        return year;
    }

    public Integer getPages() {
        return pages;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}