package Controllers.VideoManager;

import Entities.Video.Video;

import java.util.List;

public interface VideoInteractable<VideoType extends Video> {
    public void play(VideoType video);
    public List<VideoType> search(String str);
    public List<VideoType> search(List<String> tags);
    public boolean upload(VideoType video);
}
