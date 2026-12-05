package Controllers.AccountManager;

import Controllers.LogPrintable;

public class OurAccountManager<AccountClass> extends CommonAccountManager {
    private AccountClass account; //보안성이 높은 정보입니다.

    @Override
    public boolean logIn(String id, String password) {
        return false;
    }

    @Override
    public boolean logOut() {
        return false;
    }

    @Override
    public boolean isLogIn() {
        return false;
    }

    @Override
    public int getID(){
        return 1;
    }
}
