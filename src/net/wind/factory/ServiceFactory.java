package net.wind.factory;

import net.wind.service.Service;
import net.wind.service.impl.SpendingRecordsServiceImpl;
import net.wind.vo.SpendingRecords;

public class ServiceFactory {
    public static Service<Integer, SpendingRecords> newService(){
        return new SpendingRecordsServiceImpl();
    }
}
