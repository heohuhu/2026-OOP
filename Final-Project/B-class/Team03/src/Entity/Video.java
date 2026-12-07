package Entity;

import java.util.ArrayList;

public class Video {

    // 속성
    private String title;
    private String videoId;
    private String description;
    private String channelId;
    private ArrayList<String> tags;
    private int viewCount;

    // 생성자
    public Video(String title, String videoId,
                 String description, String channelId) {
        this.title = title;
        this.videoId = videoId;
        this.description = description;
        this.channelId = channelId;
        this.tags = new ArrayList<>();
        this.viewCount = 0;
    }

    // 영상 제목 조회
    public String getTitle() {
        return title;
    }

    // 영상 고유번호 조회
    public String getVideoId() {
        return videoId;
    }

    // 영상 설명 조회
    public String getDescription() {
        return description;
    }

    // 채널 ID 조회
    public String getChannelId() {
        return channelId;
    }

    // 태그 목록 조회
    public ArrayList<String> getTags() {
        return new ArrayList<>(tags);
    }

    // 태그 추가
    public void addTag(String tag) {
        tags.add(tag);
    }

    // 태그 삭제
    public void removeTag(String tag) {
        tags.remove(tag);
    }

    // 조회수 확인
    public int getViewCount() {
        return viewCount;
    }

    // 조회수 증가
    public void increaseViewCount() {
        viewCount++;
    }

    // 영상 제목 변경
    public void setTitle(String title) {
        this.title = title;
    }

    // 영상 설명 변경
    public void setDescription(String description) {
        this.description = description;
    }
}
