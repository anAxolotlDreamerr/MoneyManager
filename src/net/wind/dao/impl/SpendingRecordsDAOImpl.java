package net.wind.dao.impl;

import net.wind.dao.SpendingRecordsDAO;
import net.wind.vo.SpendingRecords;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class SpendingRecordsDAOImpl implements SpendingRecordsDAO {
    private Connection conn;            //数据库连接对象
    private PreparedStatement pstmt;    //数据库操作对象
    public SpendingRecordsDAOImpl(Connection conn){
        this.conn = conn;
    }
    @Override
    public boolean doCreate(SpendingRecords vo) throws SQLException {
        String sql = "INSERT INTO records(name,record_date,pay_method,price) VALUES(?,?,?,?)";
        this.pstmt = conn.prepareStatement(sql);
        this.pstmt.setString(1,vo.getName());
        this.pstmt.setDate(2,vo.getRecord_date());
        this.pstmt.setString(3, vo.getPay_method().toString());
        this.pstmt.setBigDecimal(4,vo.getPrice());
        return this.pstmt.executeUpdate()>0;
    }

    @Override
    public boolean doUpdate(SpendingRecords vo) throws SQLException {
        String sql = "UPDATE records SET name=?,record_date=?,pay_method=?,price=? WHERE id=?";
        this.pstmt = conn.prepareStatement(sql);
        this.pstmt.setString(1,vo.getName());
        this.pstmt.setDate(2,vo.getRecord_date());
        this.pstmt.setString(3, vo.getPay_method().toString());
        this.pstmt.setBigDecimal(4,vo.getPrice());
        this.pstmt.setInt(5,vo.getId());
        return this.pstmt.executeUpdate()>0;
    }

    @Override
    public int doRemove(Set<Integer> ids) throws SQLException {
        StringBuffer sql =new StringBuffer("DELETE FROM records WHERE id IN (");
        for(Integer id : ids){
            sql.append(id+",");
        }
        sql.replace(sql.length()-1,sql.length(),")");
        this.pstmt = conn.prepareStatement(sql.toString());
        return pstmt.executeUpdate();
    }

    @Override
    public SpendingRecords findByID(Integer id) throws SQLException {
        String sql = "SELECT id,name,record_date,pay_method,price FROM records WHERE id=?";
        this.pstmt = conn.prepareStatement(sql);
        this.pstmt.setInt(1,id);
        ResultSet rs = this.pstmt.executeQuery();
        SpendingRecords vo = null;
        if(rs.next()){
            vo = new SpendingRecords();
            vo.setId(rs.getInt("id"))
                    .setName(rs.getString("name"))
                    .setRecord_date(rs.getDate("record_date"))
                    .setPay_method(rs.getString("pay_method"))
                    .setPrice(rs.getBigDecimal("price"));
        }
        return vo;
    }

    @Override
    public List<SpendingRecords> findAll() throws SQLException {
        String sql = "SELECT id,name,record_date,pay_method,price FROM records";
        this.pstmt = conn.prepareStatement(sql);
        ResultSet rs = this.pstmt.executeQuery();
        List<SpendingRecords> all=null;
        boolean sign = true;
        while(rs.next()){
            if(sign) all = new ArrayList<>();
            sign=false;
            all.add(new SpendingRecords().setId(rs.getInt("id"))
                    .setName(rs.getString("name"))
                    .setRecord_date(rs.getDate("record_date"))
                    .setPay_method(rs.getString("pay_method"))
                    .setPrice(rs.getBigDecimal("price")));
        }
        return all;
    }

    @Override
    public List<SpendingRecords> findAllSplit(String column, String keyWord, Integer currentPage, Integer lineSize) throws SQLException {
        String sql = "SELECT id,name,record_date,pay_method,price FROM records WHERE "
                +column+" LIKE "+"\""+"%"+keyWord+"%"+"\""+" LIMIT "+(currentPage-1)*lineSize+" OFFSET "+lineSize;
        this.pstmt = conn.prepareStatement(sql);
        ResultSet rs = this.pstmt.executeQuery();
        List<SpendingRecords> all=null;
        boolean sign = true;
        while(rs.next()){
            if(sign) all = new ArrayList<>();
            sign=false;
            all.add(new SpendingRecords().setId(rs.getInt("id"))
                    .setName(rs.getString("name"))
                    .setRecord_date(rs.getDate("record_date"))
                    .setPay_method(rs.getString("pay_method"))
                    .setPrice(rs.getBigDecimal("price")));
        }
        return all;
    }

    @Override
    public Integer getAllCount(String column, String keyWord) throws SQLException {
        String sql = "SELECT id,name,record_date,pay_method,price FROM records WHERE "
                +column+" LIKE "+"\""+"%"+keyWord+"%"+"\"";
        this.pstmt = conn.prepareStatement(sql);
        ResultSet rs = this.pstmt.executeQuery();
        Integer num = 0;
        while(rs.next()){
            num++;
        }
        return num;
    }
}
