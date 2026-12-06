package Controllers.AccountManager;

public class OurAccountManager<AccountType> extends CommonAccountManager<AccountType> {
    private AccountType account; //보안성이 높은 정보입니다.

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
