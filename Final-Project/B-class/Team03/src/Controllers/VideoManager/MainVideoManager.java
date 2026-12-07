package Controllers.VideoManager;

import java.util.List;

public class MainVideoManager<VideoType> extends CommonVideoManager<VideoType>{

    @Override
    public void play(VideoType video) {

    }

    @Override
    public List<VideoType> searchByName(String str) {
        return List.of();
    }

    @Override
    public List<VideoType> searchByTag(List<String> tags) {
        return List.of();
    }

    @Override
    public boolean upload(VideoType video) {
        return true;
    }
}
