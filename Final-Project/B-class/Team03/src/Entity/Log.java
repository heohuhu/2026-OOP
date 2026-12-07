package Entity;

import java.time.LocalDateTime;

public class Log {

    // 속성
    private String userId;
    private String actionType;
    private String content;
    private LocalDateTime timestamp;

    // 생성자
    public Log(String userId, String actionType, String content) {
        this.userId = userId;
        this.actionType = actionType;
        this.content = content;
        this.timestamp = LocalDateTime.now();
    }

    // 행동한 사용자 ID 조회
    public String getUserId() {
        return userId;
    }

    // 행동 종류 조회
    public String getActionType() {
        return actionType;
    }

    // 행동 내용 조회
    public String getContent() {
        return content;
    }

    // 행동 발생 시간 조회
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}