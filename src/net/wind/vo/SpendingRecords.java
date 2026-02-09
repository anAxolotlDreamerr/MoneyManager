package net.wind.vo;
import net.wind.dao.SpendingRecordsDAO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;


public class SpendingRecords implements Serializable {
    private Integer id;
    private String name;
    private Date record_date;
    private PayMethod pay_method;
    private BigDecimal price;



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
}
