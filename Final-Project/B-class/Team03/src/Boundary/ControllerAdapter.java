package Boundary;

import Controllers.AccountManager.CommonAccountManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** 원본 Controller에 실제로 선언된 메서드만 호출한다. */
public final class ControllerAdapter implements UiController {
    private final CommonAccountManager accounts;

    public ControllerAdapter(CommonAccountManager accounts) {
        this.accounts = Objects.requireNonNull(accounts);
    }
    @Override
    public Status login(String id, String password) {
        return accounts.logIn(id, password) ? Status.SUCCESS : Status.FAILED;
    }
    @Override
    public boolean isLoggedIn() { return accounts.isLogIn(); }
    @Override
    public Status deleteAccount() {
        if (!accounts.isLogIn()) return Status.LOGIN_REQUIRED;
        return accounts.deleteAccount() ? Status.SUCCESS : Status.FAILED;
    }
    @Override
    public Status createAccount(String id, String password) {
        // 원본에 가입 메서드가 없음. C 담당자 구현 후 이 부분만 연동.
        return Status.UNAVAILABLE;
    }
    @Override
    public Optional<List<SearchResult>> search(String keyword) {
        // 원본에 영상/채널 검색 API 및 사용 가능한 영상 데이터가 없음.
        return Optional.empty();
    }
    @Override
    public Status subscribe(String channel) {
        // 원본에 구독 API 없음.
        return Status.UNAVAILABLE;
    }
}
