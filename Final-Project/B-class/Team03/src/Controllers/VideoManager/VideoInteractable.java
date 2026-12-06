package Controllers.VideoManager;

import java.util.List;

public interface VideoInteractable<VideoType> {
    public void play(VideoType video);
    abstract List<VideoType> searchByName(String str);
    abstract List<VideoType> searchByTag(List<String> tags);
}
