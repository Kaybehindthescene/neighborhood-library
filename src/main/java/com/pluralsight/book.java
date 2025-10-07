package com.pluralsight;

import java.awt.print.Book;

public class Book {
   private int id;
   private String isbn;
   private String title;
   private boolean isCheckedout;
   private String checkedOutto;

   public Book(int id, String isbn, String title){
       this.id = id;
       this.isbn = isbn;
       this.title = title;
       this.isCheckedout = false;
       this.checkedOutto = "";
   }

    public String getCheckedOutto() {
        return checkedOutto;
    }

    public void setCheckedOutto(String checkedOutto) {
        this.checkedOutto = checkedOutto;
    }

    public boolean isCheckedout() {
        return isCheckedout;
    }

    public void setCheckedout(boolean checkedout) {
        isCheckedout = checkedout;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void checkOut(String name) {
        if (!isCheckedout) {
            this.checkedOutto = name;
            this.isCheckedout = true;
        }

    }
    public void checkIn() {
        this.checkedOutto = "";
        this.isCheckedout = false;
    }



}

