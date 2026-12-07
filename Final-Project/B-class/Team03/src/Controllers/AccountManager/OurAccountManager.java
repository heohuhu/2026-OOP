package Controllers.AccountManager;

public class OurAccountManager<AccountType> extends CommonAccountManager<AccountType> {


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
        return account != null;
    }

    @Override
    public int getID(){
        return 1;
    }
}
