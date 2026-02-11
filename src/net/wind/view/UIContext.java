package net.wind.view;

import net.wind.service.Service;
import net.wind.view.buttons.AddButton;
import net.wind.view.buttons.ConnectButton;
import net.wind.view.buttons.DeleteButton;
import net.wind.view.buttons.FreshButton;
import net.wind.view.tables.RecordsTable;
import net.wind.view.windows.Window;
import net.wind.vo.SpendingRecords;

import javax.swing.*;

public class UIContext {
    private static final Window window  = new Window();
    private static final ConnectButton connectButton = new ConnectButton();
    private static Service<Integer, SpendingRecords> service;
    private static final FreshButton freshButton = new FreshButton();
    private static RecordsTable table = new RecordsTable();
    private static AddButton addButton = new AddButton();
    private static DeleteButton deleteButton = new DeleteButton();

    public static RecordsTable getTable(){return table;}
    public static Service<Integer,SpendingRecords> getService(){return service;}
    public static FreshButton getFreshButton(){return freshButton;}
    public static Window getWindow(){return window;}

    public static void setService(Service<Integer,SpendingRecords> service){UIContext.service = service;}


    public void start(){
        window.show();
        window.add(table.getScrollPane());
        window.add(connectButton.getButton());
        window.add(freshButton.getButton());
        window.add(addButton.getButton());
        window.add(deleteButton.getButton());
    }


}
