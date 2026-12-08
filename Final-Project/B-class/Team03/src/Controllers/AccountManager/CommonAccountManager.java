/*
## 본 클래스는 플랫폼 내의 고유 계정을 대상으로함(ID, 비밀번호 변경 등 계정 관리 기능이 요구되는 대상)
*/
package Controllers.AccountManager;

import Controllers.LogPrintable;
import Entities.Account.Account;

public abstract class CommonAccountManager<AccountType extends Account> implements LogPrintable, AccountLoginable {
    protected AccountType account; //보안성이 높은 정보입니다. 현재 로그인한 계정입니다.

    protected String getID(){
        return account.getId();
    };

    //현재 로그인한 계정이 내부 플랫폼의 계정인지 여부를 반환합니다.
    protected abstract boolean isPlatformAccount();
}
