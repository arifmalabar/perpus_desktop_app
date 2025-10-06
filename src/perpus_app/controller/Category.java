/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpus_app.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import perpus_app.config.ConnectDB;

/**
 *
 * @author arif
 */
public class Category {
    private String table_name;
    private String category_name;
    private UUID id;

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }

    public String getTable_name() {
        return table_name;
    }

    public UUID getId() {
        return id;
    }

    public Category() {
        this.table_name = "categories";
    }
    
    public List<Map<String, String>> showCategory() throws Exception
    {
        PreparedStatement ps = ConnectDB.koneksi().prepareCall("SELECT * FROM category");
        ResultSet rs = ps.executeQuery();
        List<Map<String, String>> data = new ArrayList<Map<String, String>>();
        while(rs.next())
        {
            Map<String, String> item = new HashMap<>();
            item.put("id", rs.getString("id").toString());
            item.put("category_name", rs.getString("category_name"));
            data.add(item);
        }
        return data;
    }
}
