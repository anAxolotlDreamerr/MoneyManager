package net.wind.view.buttons;


import net.wind.view.UIContext;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FreshButton implements ActionListener {
    private final JToggleButton button = new JToggleButton("刷新");
    public FreshButton(){
        button.setFont(new Font("",Font.BOLD,12));
        button.setBounds(795,70,100,40);
        this.button.addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(button.isSelected()){
            try {
                fresh();
                button.setText("刷新成功!");
                button.setSelected(false);
            }catch (Exception ex){
                ex.printStackTrace();
                button.setText("刷新失败");
                button.setSelected(false);
            }
        }
    }
    public void fresh(){
        try {
            UIContext.getService().fresh();
            UIContext.getTable().removeAll();
            UIContext.getTable().addAll(UIContext.getService().list());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public JToggleButton getButton(){
        return this.button;
    }
}
