package Controllers.AccountManager;

// 현재 플랫폼 내의 계정에 대한 상호작용 동작입니다.
// 구글 계정 등, 외부 플랫폼 계정에는 수행할 수 없는 동작입니다.
public interface AccountInteractable {
    public boolean deleteAccount();
    public void changePassword(String password);
    public void changeID(String ID);
}
