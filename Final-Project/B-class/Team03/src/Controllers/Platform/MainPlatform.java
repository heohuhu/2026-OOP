package Controllers.Platform;


import Controllers.AccountManager.AccountLoginable;
import Controllers.AccountManager.CommonAccountManager;
import Controllers.VideoManager.CommonVideoManager;
import Controllers.VideoManager.VideoInteractable;

import java.util.List;

public class MainPlatform<AccountType, VideoType>
        extends CommonPlatform<AccountType, VideoType>
{


    @Override
    public boolean upload(VideoType video) {
        return false;
    }
}
