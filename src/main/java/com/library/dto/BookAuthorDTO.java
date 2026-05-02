package com.library.dto;

public class BookAuthorDTO {
    private Long   bookId;
    private String title;
    private String genre;
    private Integer publishYear;
    private Double  price;
    private String  authorName;
    private String  authorCountry;

    public BookAuthorDTO(Long bookId, String title, String genre,
                         Integer publishYear, Double price,
                         String authorName, String authorCountry) {
        this.bookId        = bookId;
        this.title         = title;
        this.genre         = genre;
        this.publishYear   = publishYear;
        this.price         = price;
        this.authorName    = authorName;
        this.authorCountry = authorCountry;
    }

    public Long    getBookId()        { return bookId; }
    public String  getTitle()         { return title; }
    public String  getGenre()         { return genre; }
    public Integer getPublishYear()   { return publishYear; }
    public Double  getPrice()         { return price; }
    public String  getAuthorName()    { return authorName; }
    public String  getAuthorCountry() { return authorCountry; }
}
