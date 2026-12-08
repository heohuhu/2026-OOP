package Controllers.AccountManager;

import Entities.Account.Account;

public class OurAccountManager<AccountType extends Account> extends CommonAccountManager<AccountType> implements AccountInteractable {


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
        return account != null;
    }

    @Override
    protected boolean isPlatformAccount() {
        return true;
    }

    @Override
    public boolean deleteAccount() {
        return false;
    }

    @Override
    public void changePassword(String password) {

    }

    @Override
    public void changeID(String ID) {

    }
}
