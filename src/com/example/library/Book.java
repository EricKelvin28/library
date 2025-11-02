package com.example.library;

import java.time.LocalDate;

public class Book {
    private long id;
    private String title;
    private Author author;
    private boolean isAvailable;
    private LocalDate registrationDate;
    private LocalDate dataUpdate;

    public Book(Long id, String title, Author author, boolean isAvaliable, LocalDate registrationDate, LocalDate dataUpdate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvaliable;
        this.registrationDate = registrationDate;
        this.dataUpdate = dataUpdate;
    }

    public long getId() {
        return this.id;
    }
    public String getTitle() {
        return this.title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Author getAuthor() {
        return author;
    }
    public void setAuthor(Author author) {
        this.author = author;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
    public LocalDate getDataUpdate() {
        return dataUpdate;
    }
    public void setDataUpdate(LocalDate dataUpdate) {
        this.dataUpdate = dataUpdate;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author=" + author +
                ", isAvailable=" + isAvailable +
                ", registrationDate=" + registrationDate +
                ", dataUpdate=" + dataUpdate +
                '}';
    }
}