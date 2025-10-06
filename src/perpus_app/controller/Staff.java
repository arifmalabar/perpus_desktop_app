/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpus_app.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import perpus_app.config.ConnectDB;
import java.sql.*;

/**
 *
 * @author arif
 */
public class Staff {
    public String id, reg_number, name, username, password;
    public Category category;
    public Rack rack;
    public Member member;
    public Book book;

    public Staff() {
        this.rack = new Rack();
        this.category = new Category();
        this.member = new Member();
        this.book = new Book();
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setReg_number(String reg_number) {
        this.reg_number = reg_number;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    
    public void insertBook() throws Exception
    {
        UUID id = this.category.getId();
        String sql = "INSERT INTO book VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setObject(1, id);
        ps.setString(2, book.getIsbn());
        ps.setString(3, book.getTitle());
        ps.setString(4, book.getPublisher());
        ps.setString(5, book.getAuthor());
        ps.setString(6, book.getYear());
        ps.setObject(7, book.getCategory_id());
        ps.setObject(8, book.getRack_id());
        ps.executeUpdate();
    }
    public void updateBook(UUID id)
    {
        
    }
    public void deleteBook(UUID id)
    {
        
    }
    public void insertCategory() throws Exception
    {
        UUID id = this.category.getId();
        String name = this.category.getCategory_name();
        String sql = "INSERT INTO category VALUES(?, ?)";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setObject(1, id);
        ps.setString(2, name);
        ps.executeUpdate();
    }
    public void updatedCategory(UUID idOld) throws Exception
    {
        UUID id = this.category.getId();
        String name = this.category.getCategory_name();
        String sql = "UPDATE category SET id=?, category_name=? WHERE id=?";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setObject(1, id);
        ps.setString(2, name);
        ps.setObject(3, idOld);
        ps.executeUpdate();
    }
    public void deleteCategory(UUID id) throws Exception
    {
        String sql = "DELETE FROM category WHERE id=?";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setObject(1, id);
        ps.executeUpdate();
    }
    
    public void insertRack() throws Exception
    {
        UUID id = this.rack.getId();
        String nama = this.rack.getRack_name();
        String number = this.rack.getRack_number();
        String sql = "INSERT INTO rack VALUES(?, ?, ?)";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setObject(1, id);
        ps.setString(2, nama);
        ps.setString(3, number);
        ps.executeUpdate();
    }
    public void updateRack(UUID oldId) throws Exception
    {
        UUID id = this.rack.getId();
        String nama = this.rack.getRack_name();
        String number = this.rack.getRack_number();
        String sql = "UPDATE rack SET rack_name=?, rack_number =? WHERE id=?";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setString(1, nama);
        ps.setString(2, number);
        ps.setObject(3, oldId);
        ps.executeUpdate();
    }
    public void deleteRack(UUID id) throws Exception
    {
        String sql = "DELETE FROM rack WHERE id=?";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setObject(1, id);
        ps.executeUpdate();
    }
    public void createNewMember() throws Exception
    {
        String sql = "INSERT INTO member VALUES(?,?,?,?)";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setObject(1, this.member.getId());
        ps.setString(2, this.member.getName());
        ps.setString(3, this.member.getGender());
        ps.setString(4, this.member.getAddress());
        ps.executeUpdate();
    }
    public void deleteMember(UUID id) throws Exception
    {
        String sql = "DELETE FROM member WHERE id=?";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setObject(1, id);
        ps.executeUpdate();
    }
    public void updateMember(UUID id) throws Exception
    {
        String sql = "UPDATE member SET name=?, address =?, gender=? WHERE id=?";
        PreparedStatement ps = ConnectDB.koneksi().prepareStatement(sql);
        ps.setString(1, member.getName());
        ps.setString(2, member.getAddress());
        ps.setString(3, member.getGender());
        ps.setObject(4, id);
        ps.executeUpdate();
    }
}
