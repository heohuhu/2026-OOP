/*
## 본 클래스는 플랫폼 내의 고유 계정을 대상으로함(ID, 비밀번호 변경 등 계정 관리 기능이 요구되는 대상)
*/
package Controllers.AccountManager;

import Controllers.LogPrintable;

public abstract class CommonAccountManager<AccountType> implements LogPrintable, AccountLoginable<AccountType> {
    protected AccountType account; //보안성이 높은 정보입니다.

    protected abstract int getID();
}
