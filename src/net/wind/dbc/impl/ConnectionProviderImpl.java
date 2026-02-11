package net.wind.dbc.impl;


import net.wind.dbc.ConnectionProvider;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
/**
 *ConnectionProvider 的骨架类
 * @author Chris Winston
 */
public class ConnectionProviderImpl implements ConnectionProvider {
    private String DBURL;
    private String DBUSER;
    private String PASSWORD;

    public ConnectionProviderImpl() {
        this.fresh();
    }

    @Override
    public final Connection newConnection() throws RuntimeException {
        if (DBURL != null && DBUSER != null && PASSWORD != null) {
            try {
                return DriverManager.getConnection(DBURL, DBUSER, PASSWORD);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        throw new RuntimeException("连接错误");
    }

    @Override
    public final boolean fresh() {
        Properties properties;
        InputStream in = null;
        in = ConnectionProviderImpl.class.getResourceAsStream("/resource/database/dev.xml");
        if (in == null) {
            throw new RuntimeException("配置文件未找到: /resource/database/dev.xml");
        }
        properties = new Properties();
        try {
            properties.loadFromXML(in);
        } catch (IOException e) {
            throw new RuntimeException("dev.xml文件错误", e);
        }
        DBURL = properties.getProperty("db.url");
        DBUSER = properties.getProperty("db.user");
        PASSWORD = properties.getProperty("db.password");
        try {
            in.close();
            return true;
        } catch (IOException e) {
            throw new RuntimeException("输入流关闭失败", e);
        }
    }
}