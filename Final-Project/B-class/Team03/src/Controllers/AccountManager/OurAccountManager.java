package Controllers.AccountManager;

import Controllers.LogPrintable;

public class OurAccountManager<AccountClass> extends CommonAccountManager {
    private AccountClass account; //보안성이 높은 정보입니다.

    @Override
    protected boolean isOtherLetter(String string) {
        return false;
    }

    @Override
    public boolean isValidID(String ID) {
        return false;
    }

    @Override
    public boolean isValidPassword(String password) {
        return false;
    }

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
    public boolean deleteAccount() {
        return false;
    }

    @Override
    public boolean changePassword(String newPassword) {
        return false;
    }

    @Override
    public int getID(){
        return 1;
    }
}
