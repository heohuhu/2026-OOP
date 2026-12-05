package Controllers.AccountManager;

public class GoogleAccountManager extends CommonAccountManager{

    @Override
    protected int getID() {
        return 0;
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
}
