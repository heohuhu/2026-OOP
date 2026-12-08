package Boundary;

import java.util.List;
import java.util.Optional;

/** Boundary가 사용하는 기능 계약. 실제 Controller 연결은 Adapter에만 둔다. */
public interface UiController {
    enum Status { SUCCESS, FAILED, UNAVAILABLE, LOGIN_REQUIRED, ALREADY_SUBSCRIBED }

    Status login(String id, String password);
    Status createAccount(String id, String password);
    Status deleteAccount();
    boolean isLoggedIn();
    // Optional.empty(): 아직 검색 API 없음. 빈 List: 검색 결과 없음.
    Optional<List<SearchResult>> search(String keyword);
    Status subscribe(String channel);
}
