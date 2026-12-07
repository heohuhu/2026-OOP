package Entity;

import java.util.ArrayList;

public class Channel {

    // 속성
    private String channelId;
    private String channelName;
    private ArrayList<Video> videos;
    private ArrayList<String> subscribers;

    // 생성자
    public Channel(String channelId, String channelName) {
        this.channelId = channelId;
        this.channelName = channelName;
        this.videos = new ArrayList<>();
        this.subscribers = new ArrayList<>();
    }

    // 채널 ID 조회
    public String getChannelId() {
        return channelId;
    }

    // 채널 이름 조회
    public String getChannelName() {
        return channelName;
    }

    // 채널 이름 변경
    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    // 영상 목록 조회
    public ArrayList<Video> getVideos() {
        return new ArrayList<>(videos);
    }

    // 영상 추가
    public void addVideo(Video video) {
        videos.add(video);
    }

    // 영상 삭제
    public void removeVideo(Video video) {
        videos.remove(video);
    }

    // 구독자 목록 조회
    public ArrayList<String> getSubscribers() {
        return new ArrayList<>(subscribers);
    }

    // 구독자 추가
    public void addSubscriber(String userId) {
        subscribers.add(userId);
    }

    // 구독자 삭제
    public void removeSubscriber(String userId) {
        subscribers.remove(userId);
    }

    // 구독자 수 조회
    public int getSubscriberCount() {
        return subscribers.size();
    }
}