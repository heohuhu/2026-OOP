package Controllers.Server;

//모든 서버가 가져야 할 기본 기능을 정의합니다.
//아래 내용을 반드시 구현해야 하기 때문에 Interface를 사용했습니다.
public interface Connectable<ServerClass> {
    public void ping();
    public String getConnectStatus();
    public ServerClass getConnectedServer();
}
