package Controllers.DataManager;

public interface AccountDataManageable<AccountType> {
    public String getUserName(AccountType account);
    public String getID(AccountType account);

}
