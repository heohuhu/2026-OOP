package Controllers.ChannelManager;

import Entity.Account;
import Entity.Channel;
import Entity.Video;

import java.util.List;

public abstract class CommonChannelManager implements ChannelInteractable{
    protected Channel channel;

    @Override
    public String getName() {
        return channel.getChannelName();
    }

    @Override
    public int getSubscription() {
        return 0;
    }

    @Override
    public boolean isSubscription() {
        return false;
    }

    public void do_subscript(Account account) {

    }

    @Override
    public void do_subscript(){

    }

    @Override
    public void cancel_subscript() {

    }

    @Override
    public List<Video> getVideos() {
        return List.of();
    }
}
