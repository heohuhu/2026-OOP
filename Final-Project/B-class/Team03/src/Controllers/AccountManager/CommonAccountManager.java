/*
## 본 클래스는 플랫폼 내의 고유 계정을 대상으로함(ID, 비밀번호 변경 등 계정 관리 기능이 요구되는 대상)
*/
package Controllers.AccountManager;

import Controllers.LogPrintable;

public abstract class CommonAccountManager implements LogPrintable, AccountManageable {
    protected abstract boolean isOtherLetter(String string);

    //매개변수로 전달받은 데이터가 사용 가능한 ID인지 반환합니다.
    public abstract boolean isValidID(String ID);

    //매개변수로 전달받은 데이터가 사용 가능한 password인지 반환합니다.
    public abstract boolean isValidPassword(String password);

    //현재 로그인된 계정에서 탈퇴합니다. 관련 동작을 처리합니다. 실패하면 false를 반환합니다.
    public abstract boolean deleteAccount();

    //현재 로그인된 계정의 비밀번호를 변경합니다. 실패하면 false를 반환합니다.
    public abstract boolean changePassword(String newPassword);

    public abstract int getID();
}
