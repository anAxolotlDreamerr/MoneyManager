package net.wind.view.tables;
import net.wind.vo.SpendingRecords;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class RecordsTable {
    private final DefaultTableModel tableModel;
    private final JScrollPane scrollPane;
    private final String[] titles = {"id","name","data","method","price"};
    private List<SpendingRecords> records;

    public RecordsTable(){
        tableModel = new DefaultTableModel(){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for(String title : titles) tableModel.addColumn(title);
        scrollPane = new JScrollPane(new JTable(tableModel));
        scrollPane.setBounds(10,20,700,500);
    }

    public void addRow(SpendingRecords sr){
        String[] row = new String[titles.length];
        row[0] =sr.getStringId();
        row[1] = sr.getName();
        row[2] =sr.getStringDate();
        row[3] = sr.getStringMethod();
        row[4] = sr.getStringPrice();
        tableModel.addRow(row);
    }

    public void addAll(List<SpendingRecords> srs){
        if(srs != null) for(SpendingRecords sr : srs)addRow(sr);
    }

    public void removeRow(Integer id){
        for(int i =0; i<tableModel.getRowCount();i++) {
            if(tableModel.getValueAt(i, 0).equals(id.toString())){
                tableModel.removeRow(i);
                break;
            }
        }
    }

    public void removeAll(){
        while(tableModel.getRowCount()>=1){
            tableModel.removeRow(0);
        }
    }

    public void updateRow(SpendingRecords sr){
        int row = -1;
        for(int i =0; i<tableModel.getRowCount();i++) {
            if(tableModel.getValueAt(i, 0).equals(sr.getId().toString())){
                row=i;
                break;
            }
        }
        if(row != -1){
            tableModel.setValueAt(sr.getName(),row,1);
            tableModel.setValueAt(sr.getStringDate(),row,2);
            tableModel.setValueAt(sr.getStringMethod(),row,3);
            tableModel.setValueAt(sr.getStringPrice(),row,4);
        }
    }

    public JScrollPane getScrollPane(){
        return this.scrollPane;
    }
}
