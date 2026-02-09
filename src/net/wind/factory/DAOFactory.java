package net.wind.factory;

import net.wind.dao.DAO;
import net.wind.dao.impl.SpendingRecordsDAOImpl;
import net.wind.vo.SpendingRecords;

import java.sql.Connection;

public class DAOFactory {
    public static DAO<Integer, SpendingRecords> newDAO(Connection connection){
        return new SpendingRecordsDAOImpl(connection);
    }
}
