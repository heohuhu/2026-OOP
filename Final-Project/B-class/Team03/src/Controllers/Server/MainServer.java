package Controllers.Server;

import Controllers.AccountManager.AccountManager;
import Controllers.DataManager.DataManager;
import Controllers.LogPrintable;

public class MainServer extends CommonServer implements LogPrintable {
    private AccountManager accountManager;
    private DataManager dataManager;

    public MainServer(){
        accountManager = new AccountManager();
        dataManager = new DataManager();
    }
}