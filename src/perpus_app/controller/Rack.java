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
public class Rack {
    private String table_name;
    private String rack_number, rack_name;
    private UUID id;

    public String getRack_number() {
        return rack_number;
    }

    public void setRack_number(String rack_number) {
        this.rack_number = rack_number;
    }

    public String getRack_name() {
        return rack_name;
    }

    public void setRack_name(String rack_name) {
        this.rack_name = rack_name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
    
    public Rack() {
        this.table_name = "racks";
    }
    public List<Map<String, String>> showRack() throws Exception
    {
        PreparedStatement ps = ConnectDB.koneksi().prepareCall("SELECT * FROM rack");
        ResultSet rs = ps.executeQuery();
        List<Map<String, String>> data = new ArrayList<Map<String, String>>();
        while(rs.next())
        {
            Map<String, String> item = new HashMap<>();
            item.put("id", rs.getString("id").toString());
            item.put("rack_name", rs.getString("rack_name"));
            item.put("rack_number", rs.getString("rack_number"));
            data.add(item);
        }
        return data;
    }
    
}
