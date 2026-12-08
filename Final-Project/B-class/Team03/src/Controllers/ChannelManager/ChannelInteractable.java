package Controllers.ChannelManager;

import Entities.Video.Video;

import java.util.List;

public interface ChannelInteractable {
    public String getName();
    public int getSubscription();
    public boolean isSubscription();
    public void do_subscript();
    public void cancel_subscript();
    public List<Video> getVideos();
}
