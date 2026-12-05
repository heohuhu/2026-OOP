package Controllers.VideoManager;

import java.util.List;

public class MainVideoManager<VideoType> extends CommonVideoManager<VideoType>{

    @Override
    void play(Object video) {

    }

    @Override
    List<VideoType> searchByName(String str) {
        return List.of();
    }

    @Override
    List<VideoType> searchByTag(List<String> tags) {
        return List.of();
    }

    public MainVideoManager(){
        printInformation("VideoManager 생성");
        printLog("Hello World!");
        printErrorLog("No Connection");
    }
}
