package Controllers.VideoManager;

import Controllers.LogPrintable;
import Entities.Video.Video;

import java.util.List;

//영상 관련 동작을 제어하는 클래스입니다.
public abstract class CommonVideoManager<VideoType extends Video> implements LogPrintable, VideoInteractable<VideoType> {
    @Override
    public abstract void play(VideoType video);


}
