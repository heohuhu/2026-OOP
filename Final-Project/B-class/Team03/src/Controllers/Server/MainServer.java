package Controllers.Server;

import Controllers.LogPrintable;
import Controllers.Platform.CommonPlatform;
import Controllers.Platform.MainPlatform;
import Entities.Account.Account;
import Entities.Video.Video;

public class MainServer extends CommonServer implements LogPrintable {
    private MainPlatform<Account, Video> platform;

    //매번 connect 를 수행할 때마다 초기화됩니다.
    @Override
    public boolean connect() {
        platform = new MainPlatform<Account, Video>();
        return true;
    }

    @Override
    public boolean getConnectStatus() {
        return platform != null;
    }

    @Override
    public MainPlatform<Account, Video>  getConnectedPlatform() {
        return platform;
    }
}