package Controllers.Server;

import Controllers.LogPrintable;
import Controllers.Platform.MainPlatform;

public class MainServer extends CommonServer implements LogPrintable {
    public MainServer(){

    }


    @Override
    public boolean connect() {
        platform = new MainPlatform<Object, Object>();
        return true;
    }
}