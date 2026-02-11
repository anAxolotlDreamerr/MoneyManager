package net.wind.view.buttons;

import net.wind.factory.ServiceFactory;
import net.wind.view.UIContext;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConnectButton implements ActionListener {
    private final JToggleButton button = new JToggleButton("连接");
    public ConnectButton(){
        button.setFont(new Font("",Font.BOLD,12));
        button.setBounds(795,15,100,40);
        this.button.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(button.isSelected()){
            try {
                try {
                    UIContext.getService().close();
                }catch (Exception exception){}finally {
                    UIContext.setService(ServiceFactory.newService());
                    UIContext.getTable().removeAll();
                    UIContext.getTable().addAll(UIContext.getService().list());
                    button.setText("连接成功!");
                    button.setSelected(false);
                }
            }catch (Exception ex){
                ex.printStackTrace();
                button.setText("连接失败");
                button.setSelected(false);
            }

        }
    }
    public JToggleButton getButton(){
        return this.button;
    }

}
