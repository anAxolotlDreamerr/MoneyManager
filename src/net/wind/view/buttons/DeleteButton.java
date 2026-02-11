package net.wind.view.buttons;

import net.wind.view.UIContext;
import net.wind.view.text.Text;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import java.util.Set;


public class DeleteButton implements ActionListener {
    private final JButton button = new JButton("删除");
    private final Text id = new Text.Builder().text("例:5,1,2")
            .title("ID号(用,分隔开)")
            .fontSize(12)
            .setBounds(845,185,50,40)
            .gap(30)
            .build();

    public JButton getButton() {
        return button;
    }

    public DeleteButton(){
        button.setFont(new Font("", Font.BOLD,12));
        button.setBounds(735,185,100,40);
        button.addActionListener(this);
        id.addTo(UIContext.getWindow().get());
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String[] idsS = id.getString().split(",");
            Set<Integer> ids = new HashSet<>();
            for (int i =0;i<idsS.length;i++)ids.add(Integer.parseInt(idsS[i]));
            for (Integer id : ids) UIContext.getTable().removeRow(id);
            UIContext.getService().delete(ids);
            id.setText("");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
