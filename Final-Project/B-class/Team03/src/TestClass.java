import Controllers.LogPrintable;

public class TestClass implements LogPrintable {
    @Override
    public void printLog(String s) {
        System.out.println("HI");
    }

    @Override
    public void printErrorLog(String s) {
        System.out.println("Error");
    }
}
