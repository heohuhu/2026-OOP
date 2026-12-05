package Controllers.Server;

import Controllers.LogPrintable;

// 서버(Controller)들의 기본 기능을 정의합니다. 때문에 abstract class를 사용합니다.
public abstract class CommonServer implements LogPrintable {
    public abstract boolean connect();

    // 서버 응답 여부를 출력하는 함수입니다.
    // LogPrintable의 print 함수를 오버라이딩하면 출력할 방식을 변경할 수 있습니다.
    public void ping(){
        printLog("pong");
    }

    public abstract String getConnectStatus();
}
