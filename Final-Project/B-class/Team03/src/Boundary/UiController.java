package Boundary;

import java.util.List;

public interface UiController {

    boolean createAccount(String id, String password);

    boolean login(String id, String password);

    boolean deleteAccount(String id, String password);

    List<String> searchVideo(String keyword);
}