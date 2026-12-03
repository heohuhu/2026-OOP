package Boundary;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

public class DemoController implements UiController {

    private final Map<String, String> accounts = new HashMap<>();

    private final List<String> videos = Arrays.asList(
            "Java 프로그래밍 기초",
            "Java 객체지향프로그래밍",
            "Python 기초 강의",
            "게임 개발 입문",
            "데이터베이스 기초"
    );

    @Override
    public boolean createAccount(String id, String password) {

        if (id.trim().isEmpty() || password.trim().isEmpty()
                || accounts.containsKey(id)) {
            return false;
        }

        accounts.put(id, password);
        return true;
    }

    @Override
    public boolean login(String id, String password) {

        return accounts.containsKey(id)
                && accounts.get(id).equals(password);
    }

    @Override
    public boolean deleteAccount(String id, String password) {

        if (login(id, password)) {
            accounts.remove(id);
            return true;
        }

        return false;
    }

    @Override
    public List<String> searchVideo(String keyword) {

        List<String> results = new ArrayList<>();

        for (String video : videos) {
            if (video.toLowerCase(Locale.ROOT)
                    .contains(keyword.toLowerCase(Locale.ROOT))) {
                results.add(video);
            }
        }

        return results;
    }
}