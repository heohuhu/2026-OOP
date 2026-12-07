package Entity;

import java.util.ArrayList;

public class Account {
       // 속성
    private String userId;
    private String password;
    private String nickname;
    private ArrayList<Subscription> subscriptions;

        // 생성자
    public Account(String userId, String password, String nickname) {
        this.userId = userId;
        this.password = password;
        this.nickname = nickname;
        this.subscriptions = new ArrayList<>();
    }

    // 아이디 조회
    public String getUserId() {
        return userId;
    }

    // 닉네임 조회
    public String getNickname() {
        return nickname;
    }

    // 비밀번호 확인
    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    // 비밀번호 변경
    public void setPassword(String password) {
        this.password = password;
    }

    // 닉네임 변경
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    // 구독 정보 조회
    public ArrayList<Subscription> getSubscriptions() {
        return new ArrayList<>(subscriptions);
    }

    // 구독 정보 추가
    public void addSubscription(Subscription subscription) {
        subscriptions.add(subscription);
    }

    // 구독 정보 삭제
    public void removeSubscription(Subscription subscription) {
        subscriptions.remove(subscription);
    }
}
