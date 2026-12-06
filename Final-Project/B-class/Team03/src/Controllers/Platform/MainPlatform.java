package Controllers.Platform;


import Controllers.AccountManager.AccountLoginable;
import Controllers.AccountManager.CommonAccountManager;
import Controllers.VideoManager.CommonVideoManager;
import Controllers.VideoManager.VideoInteractable;

import java.util.List;

public class MainPlatform<AccountType, VideoType>
        extends CommonPlatform
        implements AccountLoginable<AccountType>, VideoInteractable<VideoType>
{
    private CommonAccountManager<AccountType> accountManager;
    private CommonVideoManager<VideoType> videoManager;

    @Override
    public AccountType logIn(String id, String password) {
        return this.accountManager.logIn(id, password);
    }

    @Override
    public boolean logOut() {
        return this.accountManager.logOut();
    }

    @Override
    public boolean isLogIn() {
        return this.accountManager.isLogIn();
    }

    @Override
    public void play(VideoType video) {
        this.videoManager.play(video);
    }

    @Override
    public List<VideoType> searchByName(String str) {
        return this.videoManager.searchByName(str);
    }

    @Override
    public List<VideoType> searchByTag(List<String> tags) {
        return this.videoManager.searchByTag(tags);
    }
}
