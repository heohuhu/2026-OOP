package Controllers.Platform;

import Controllers.AccountManager.AccountLoginable;
import Controllers.ChannelManager.ChannelInteractable;
import Controllers.VideoManager.VideoInteractable;
import Entities.Account.Account;
import Entities.Video.Video;

public abstract class CommonPlatform<AccountType extends Account, VideoType extends Video>
        implements AccountLoginable, VideoInteractable<VideoType>, ChannelInteractable {

}
