package Controllers.Server;

import Controllers.LogPrintable;
import Controllers.Platform.MainPlatform;
import Entity.Account;
import Entity.Video;

public class MainServer extends CommonServer implements LogPrintable {

    @Override
    public boolean connect() {
        platform = new MainPlatform<Account, Video>();
        return true;
    }


}