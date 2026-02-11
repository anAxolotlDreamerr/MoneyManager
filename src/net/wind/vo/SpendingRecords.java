package net.wind.vo;
import net.wind.dao.SpendingRecordsDAO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;


public class SpendingRecords implements Serializable {
    private Integer id;
    private String name;
    private Date record_date;
    private PayMethod pay_method;
    private BigDecimal price;
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public SpendingRecords setIdFromString(String id) {
        try {
            this.id = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return this;
    }
    public SpendingRecords setRecord_date(String record_date){
        try {
            this.record_date =new Date(dateFormat.parse(record_date).getTime());
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return this;
    }
    public SpendingRecords setPrice(String price){
        this.price = new BigDecimal(price);
        return this;
    }
    public SpendingRecords setId(Integer id) {
        this.id = id;
        return this;
    }
    public SpendingRecords setName(String name){
        this.name = name;
        return this;
    }
    public SpendingRecords setRecord_date(Date record_date){
        this.record_date = record_date;
        return this;
    }
    public SpendingRecords setPay_method(String pay_method){
        try {
            this.pay_method = Enum.valueOf(PayMethod.class,pay_method);
        } catch (Exception e) {
            this.pay_method = PayMethod.Others;
        }
        return this;
    }
    public SpendingRecords setPrice(BigDecimal price){
        this.price = price;
        return this;
    }

    public Integer getId() {
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public Date getRecord_date(){
        return this.record_date;
    }
    public PayMethod getPay_method(){
        return this.pay_method;
    }
    public BigDecimal getPrice(){
        return this.price;
    }

    public String getStringId(){
        return this.id.toString();
    }
    public String getStringDate(){
        return dateFormat.format(this.record_date);
    }
    public String getStringMethod(){
        return this.pay_method.toString();
    }
    public String getStringPrice(){
        return this.price.toString();
    }
}
