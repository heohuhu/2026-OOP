package Controllers.VideoManager;

import java.util.List;

public interface VideoInteractable<VideoType> {
    public void play(VideoType video);
    public List<VideoType> searchByName(String str);
    public List<VideoType> searchByTag(List<String> tags);
    public boolean upload(VideoType video);
}
