package Entity;

import java.time.LocalDateTime;

public class Subscription {

    // 속성
    private String userId;
    private String channelId;
    private LocalDateTime subscriptionDate;

    // 생성자
    public Subscription(String userId, String channelId) {
        this.userId = userId;
        this.channelId = channelId;
        this.subscriptionDate = LocalDateTime.now();
    }

    // 구독한 사용자 ID 조회
    public String getUserId() {
        return userId;
    }

    // 구독 대상 채널 ID 조회
    public String getChannelId() {
        return channelId;
    }

    // 구독 날짜 및 시간 조회
    public LocalDateTime getSubscriptionDate() {
        return subscriptionDate;
    }
}