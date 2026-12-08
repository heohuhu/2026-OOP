package Controllers.AccountManager;

import Entities.Account.Account;

public class GoogleAccountManager<AccountType extends Account> extends CommonAccountManager<AccountType>{

    @Override
    protected boolean isPlatformAccount() {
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


}
