package Controllers.Server;

import Controllers.DataManager.DataManager;
import Controllers.LogPrintable;

public class MainServer extends CommonServer implements LogPrintable {
    public MainServer(){

    }


    @Override
    public boolean connect() {
        return false;
    }

    @Override
    public String getConnectStatus() {
        return "";
    }
}