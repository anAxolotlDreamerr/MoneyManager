package net.wind.service.impl;

import net.wind.dao.DAO;
import net.wind.dbc.ConnectionProvider;
import net.wind.factory.DAOFactory;
import net.wind.factory.DBCFactory;
import net.wind.service.SpendingRecordsService;
import net.wind.vo.SpendingRecords;

import java.sql.Connection;
import java.util.List;
import java.util.Set;

public class SpendingRecordsServiceImpl implements SpendingRecordsService {
    private final ConnectionProvider connectionProvider;
    private Connection connection;

    public SpendingRecordsServiceImpl(){
        this.connectionProvider = DBCFactory.newConnectionProvider();
        connection = connectionProvider.newConnection();
    }
    @Override
    public void fresh() throws Exception{
        connection.close();
        this.connectionProvider.fresh();
        connection = connectionProvider.newConnection();
    }

    @Override
    public void close() throws Exception{
        connection.close();
    }

    @Override
    public boolean add(SpendingRecords vo) throws Exception {
        DAO<Integer,SpendingRecords> dao = DAOFactory.newDAO(this.connection);
        return dao.doCreate(vo);
    }

    @Override
    public boolean update(SpendingRecords vo) throws Exception {
        DAO<Integer,SpendingRecords> dao = DAOFactory.newDAO(this.connection);
        return dao.doUpdate(vo);
    }

    @Override
    public int delete(Set<Integer> ids) throws Exception {
        DAO<Integer,SpendingRecords> dao = DAOFactory.newDAO(this.connection);
        return dao.doRemove(ids);
    }

    @Override
    public SpendingRecords get(Integer id) throws Exception {
        DAO<Integer,SpendingRecords> dao = DAOFactory.newDAO(this.connection);
        return dao.findByID(id);
    }

    @Override
    public List<SpendingRecords> list() throws Exception {
        DAO<Integer,SpendingRecords> dao = DAOFactory.newDAO(this.connection);
        return dao.findAll();
    }

    @Override
    public List<SpendingRecords> listSplit(String column, String keyWord, Integer currentPage, Integer lineSize) throws Exception {
        DAO<Integer,SpendingRecords> dao = DAOFactory.newDAO(this.connection);
        return dao.findAllSplit(column,keyWord,currentPage,lineSize);
    }

    @Override
    public Integer getAllCount(String column, String keyWord) throws Exception {
        DAO<Integer,SpendingRecords> dao = DAOFactory.newDAO(this.connection);
        return dao.getAllCount(column,keyWord);
    }
}
