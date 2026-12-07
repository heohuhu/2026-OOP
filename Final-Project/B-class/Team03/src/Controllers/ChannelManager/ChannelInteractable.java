package Controllers.ChannelManager;

import Entity.Video;

import java.util.List;

public interface ChannelInteractable {
    public String getName();
    public int getSubscription();
    public void isSubscription();
    public void do_subscript();
    public void cancel_subscript();
    public List<Video> getVideos();
}
