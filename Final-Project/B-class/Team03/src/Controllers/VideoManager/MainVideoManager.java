package Controllers.VideoManager;

import Entities.Video.Video;

import java.util.List;

public class MainVideoManager<VideoType extends Video> extends CommonVideoManager<VideoType>{

    @Override
    public void play(VideoType video) {
        video.increaseViewCount();
    }

    @Override
    public List<VideoType> search(String str) {
        return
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
