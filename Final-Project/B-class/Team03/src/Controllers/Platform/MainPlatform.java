package Controllers.Platform;

import Controllers.AccountManager.CommonAccountManager;
import Controllers.VideoManager.CommonVideoManager;
import Entities.Account.Account;
import Entities.Video.Video;

import java.util.List;

public class MainPlatform<AccountType extends Account, VideoType extends Video>
        extends CommonPlatform<AccountType, VideoType>
{
    private CommonAccountManager<AccountType> accountManager;
    private CommonVideoManager<VideoType> videoManager;

    @Override
    public boolean logIn(String id, String password) {
        this.accountManager.logIn(id, password);
        return false;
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
    public List<VideoType> search(String str) {
        return this.videoManager.search(str);
    }

    @Override
    public List<VideoType> search(List<String> tags) {
        return this.videoManager.search(tags);
    }

    @Override
    public boolean upload(VideoType video) {
        return false;
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public int getSubscription() {
        return 0;
    }

    @Override
    public boolean isSubscription() {
        return false;
    }

    @Override
    public void do_subscript() {

    }

    @Override
    public void cancel_subscript() {

    }

    @Override
    public List<Video> getVideos() {
        return List.of();
    }
}
