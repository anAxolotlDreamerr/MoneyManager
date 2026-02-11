package net.wind.view.buttons;

import net.wind.view.windows.AddRecordWindow;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddButton implements ActionListener {
    private final JButton button = new JButton("添加");
    private final AddRecordWindow window = new AddRecordWindow();

    public JButton getButton() {
        return button;
    }

    public AddButton(){
        button.setFont(new Font("", Font.BOLD,12));
        button.setBounds(795,125,100,40);
        button.addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        window.show();
    }
}
