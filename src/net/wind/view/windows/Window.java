package net.wind.view.windows;

import net.wind.view.UIContext;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


public class Window extends WindowAdapter {
    private final JFrame window = new JFrame("资金管理系统");
    private final JTabbedPane tab = new JTabbedPane(JTabbedPane.TOP);
    private final JPanel recordsPage = new JPanel();

    public Window(){
        recordsPage.setBorder(BorderFactory.createTitledBorder("消费记录"));
        recordsPage.setSize(1000,600);
        recordsPage.setLayout(null);
        tab.setSize(1000,600);
        tab.addTab("消费记录",recordsPage);
        window.add(tab);
        window.setLocation(300,300);
        window.setSize(1015,635);
        window.addWindowListener(this);
        window.setLayout(null);
    }
    @Override
    public void windowClosing(WindowEvent e) {
        try {
            UIContext.getService().close();
        } catch (Exception ignored) {}finally {
            System.exit(0);
        }
    }
    public void add(Component component){
        this.recordsPage.add(component);
    }
    public void show(){
        this.window.setVisible(true);
    }
    public JPanel get(){return this.recordsPage;}
}
