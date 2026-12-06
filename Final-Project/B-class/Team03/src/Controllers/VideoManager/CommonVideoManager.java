package Controllers.VideoManager;

import Controllers.LogPrintable;

import java.util.List;

//영상 관련 동작을 제어하는 클래스입니다.
public abstract class CommonVideoManager<VideoType> implements LogPrintable, VideoInteractable<VideoType> {
    @Override
    public abstract void play(VideoType video);

    @Override
    public abstract List<VideoType> searchByName(String str);

    @Override
    public abstract List<VideoType> searchByTag(List<String> tags);
}
