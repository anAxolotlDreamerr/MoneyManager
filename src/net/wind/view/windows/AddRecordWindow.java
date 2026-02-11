package net.wind.view.windows;

import net.wind.view.UIContext;
import net.wind.view.text.Text;
import net.wind.vo.SpendingRecords;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRecordWindow {
    private final JFrame window = new JFrame("添加记录");

    public AddRecordWindow(){
        final Text name = new Text.Builder().text("例:Java教程")
                .title("商品名")
                .fontSize(12)
                .setBounds(15,50,150,40)
                .gap(30)
                .build();
        final Text data = new Text.Builder().text("例:2022-01-04")
                .title("购买日期(格式:yyyy-MM-dd)")
                .fontSize(12)
                .setBounds(180,50,150,40)
                .gap(30)
                .build();
        final Text method = new Text.Builder().text("例:Alipay")
                .title("购买方式(仅限:Alipay,WeChat,Other)")
                .fontSize(10)
                .setBounds(345,50,150,40)
                .gap(30)
                .build();
        final Text price = new Text.Builder().text("例:91.78")
                .title("价格")
                .fontSize(12)
                .setBounds(510,50,150,40)
                .gap(30)
                .build();
        final JButton cancel = new JButton("取消");
        final JButton confirm = new JButton("确认");
        window.setLocation(800,600);
        window.setSize(700,200);
        window.setLayout(null);
        cancel.setFont(new Font("",Font.BOLD,12));
        confirm.setFont(new Font("",Font.BOLD,12));
        cancel.setBounds(215,100,100,40);
        confirm.setBounds(360,100,100,40);
        confirm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SpendingRecords sr = new SpendingRecords();
                sr.setName(name.getString());
                sr.setRecord_date(data.getString());
                sr.setPay_method(method.getString());
                sr.setPrice(price.getString());
                try {
                    UIContext.getService().add(sr);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                name.setText("");
                data.setText("");
                price.setText("");
                method.setText("");
                close();
                UIContext.getFreshButton().fresh();
            }
        });
        cancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                name.setText("");
                data.setText("");
                price.setText("");
                method.setText("");
                close();
            }
        });
        name.addTo(window);
        data.addTo(window);
        method.addTo(window);
        price.addTo(window);
        window.add(cancel);
        window.add(confirm);
    }
    public void show(){
        window.setVisible(true);
    }
    public void close(){
        window.setVisible(false);
    }
}
