package Controllers.VideoManager;

import Entity.Video;

import java.util.List;

public class MainVideoManager<VideoType extends Video> extends CommonVideoManager<VideoType>{

    @Override
    public void play(VideoType video) {

    }

    @Override
    public List<VideoType> search(String str) {
        return List.of();
    }

    @Override
    public List<VideoType> search(List<String> tags) {
        return List.of();
    }

    @Override
    public boolean upload(VideoType video) {
        return true;
    }
}
