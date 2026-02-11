package net.wind.view.text;

import javax.swing.*;
import java.awt.*;

public class Text {
    public static class Builder{
        private String title;
        private String text;
        private int length;
        private int gap;
        private int size;
        private int x;
        private int y;
        private int width;
        private int height;
        public Builder(){}
        public Builder title(String title){
            this.title = title;
            return this;
        }
        public Builder text(String text){
            this.text = text;
            return this;
        }
        public Builder length(int len){
            this.length =len;
            return this;
        }
        public Builder gap(int gap){
            this.gap = gap;
            return this;
        }
        public Builder fontSize(int size){
            this.size = size;
            return this;
        }
        public Builder setBounds(int x,int y,int width,int height){
            this.x = x;
            this.y = y;
            this.width = width;
            this.height =height;
            return this;
        }
        public Text build(){
            return new Text(this);
        }
    }
    private JLabel label;
    private JTextField text;
    private String defaultText;
    private Text(Builder builder){
        this.label = new JLabel(builder.title);
        this.text = new JTextField(builder.text);
        this.text.setColumns(builder.length);
        this.text.setBounds(builder.x,builder.y,builder.width,builder.height);
        this.label.setBounds(builder.x,builder.y-builder.gap,1920,builder.height);
        this.label.setFont(new Font("",Font.BOLD,builder.size));
        defaultText = builder.text;
    }
    public void reset(){
        text.setText(defaultText);
    }
    public void addTo(Container page){
        page.add(this.label);
        page.add(this.text);
    }
    public String getString(){
        return text.getText();
    }
    public void setText(String text){
        this.text.setText(text);
    }
}
