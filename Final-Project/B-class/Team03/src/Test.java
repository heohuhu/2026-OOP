import Controllers.LogPrintable;

public class Test implements LogPrintable {
    @Override
    public void printLog(String str){
        System.out.println("******LOG******");
    }
    @Override
    public void printErrorLog(String str){
        System.out.println("******ERROR LOG******");
    }

}