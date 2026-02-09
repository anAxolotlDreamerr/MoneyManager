package net.wind.factory;

import net.wind.dbc.ConnectionProvider;
import net.wind.dbc.impl.ConnectionProviderImpl;

public class DBCFactory {
    public static ConnectionProvider newConnectionProvider(){
        return new ConnectionProviderImpl();
    }
}
