package Controllers.AccountManager;

public class GoogleAccountManager<AccountType> extends CommonAccountManager<AccountType>{

    @Override
    protected int getID() {
        return 0;
    }

    @Override
    public AccountType logIn(String id, String password) {
        return null;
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
