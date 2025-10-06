/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpus_app.model;

import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author arif
 */
public class BaseModel extends AbstractTableModel {
    private List<Map<String, String>> data;
    private String[] colName;

    public BaseModel(List<Map<String, String>> data, String[] colName) {
        this.data = data;
        this.colName = colName;
    }
    
    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return colName.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Map<String, String> item = data.get(rowIndex);
        return item.get(colName[columnIndex]);
    }

    @Override
    public String getColumnName(int column) {
        return colName[column];
    }
    
    
}
