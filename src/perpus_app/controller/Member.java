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
public class Member {
    private UUID id;
    private String member_id, name, address, gender;
    private Book book;

    public Member() {
        this.book = new Book();
    }
    

    public void setId(UUID id) {
        this.id = id;
    }

    public void setMember_id(String member_id) {
        this.member_id = member_id;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public UUID getId() {
        return id;
    }

    public String getMember_id() {
        return member_id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getGender() {
        return gender;
    }

    public Book getBook() {
        return book;
    }
    public List<Map<String, String>> getData() throws Exception
    {
        PreparedStatement ps = ConnectDB.koneksi().prepareCall("SELECT * FROM member");
        ResultSet rs = ps.executeQuery();
        List<Map<String, String>> data = new ArrayList<Map<String, String>>();
        while(rs.next())
        {
            Map<String, String> item = new HashMap<>();
            item.put("id", rs.getString("id").toString());
            item.put("name", rs.getString("name"));
            item.put("address", rs.getString("address"));
            item.put("gender", rs.getString("gender"));
            data.add(item);
        }
        return data;
    }
    public void borrowAbook()
    {
        
    }
    public void returnAbook()
    {
        
    }
}
