package Controllers.AccountManager;

public interface AccountManageable {
    //로그인을 시도합니다. 실패하면 false를 반환토록 합니다.
    public boolean logIn(String id, String password);

    //로그아웃을 시도합니다. 실패하면 false를 반환토록 합니다.
    public boolean logOut();

    //현재 AccountManager의 로그인 여부를 반환합니다.
    public boolean isLogIn();
}
