/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpus_app.controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import perpus_app.config.ConnectDB;

/**
 *
 * @author arif
 */
public class Book {
    private String table_name;
    private String isbn, title, publisher;
    private String author, year;
    private int stock;
    private UUID rack_id, category_id;

    public UUID getRack_id() {
        return rack_id;
    }

    public UUID getCategory_id() {
        return category_id;
    }

    public void setCategory_id(UUID category_id) {
        this.category_id = category_id;
    }

    public void setRack_id(UUID rack_id) {
        this.rack_id = rack_id;
    }

    public Book() {
        this.table_name = "books";
    }
    

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }


    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getAuthor() {
        return author;
    }

    public String getYear() {
        return year;
    }


    public int getStock() {
        return stock;
    }

    public List<Map<String, String>> showBook() throws Exception
    {
        PreparedStatement ps = ConnectDB.koneksi().prepareCall("SELECT * FROM book");
        ResultSet rs = ps.executeQuery();
        List<Map<String, String>> data = new ArrayList<Map<String, String>>();
        while(rs.next())
        {
            Map<String, String> item = new HashMap<>();
            item.put("id", rs.getString("id").toString());
            item.put("isbn", rs.getString("isbn"));
            item.put("title", rs.getString("publisher"));
            item.put("author", String.valueOf(rs.getInt("year")));
            item.put("category", rs.getString("category_id"));
            data.add(item);
        }
        return data;
    }
}
