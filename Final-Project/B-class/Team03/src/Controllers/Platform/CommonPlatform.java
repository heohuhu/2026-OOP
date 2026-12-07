package Controllers.Platform;

import Controllers.AccountManager.AccountLoginable;
import Controllers.VideoManager.VideoInteractable;
import Entity.Account;
import Entity.Video;

public abstract class CommonPlatform<AccountType extends Account, VideoType extends Video>
        implements AccountLoginable, VideoInteractable<VideoType> {

}
