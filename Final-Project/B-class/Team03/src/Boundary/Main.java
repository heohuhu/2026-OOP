package Boundary;

import Controllers.AccountManager.OurAccountManager;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** 실제 팀 Controller 연동 모드. */
public final class Main {
    public static void main(String[] args) {
        // 원본 MainServer에는 connect()가 아직 없다.
        // 현재 제공되는 계정 관리자만 임시 주입하고, 이후 연결 API가 확정되면 교체한다.
        UiController controller = new ControllerAdapter(new OurAccountManager<>());
        System.out.println("[실제 Controller 연동 모드] 미구현 기능은 실행되지 않습니다.");
        run(controller);
    }
    public static void run(UiController controller) {
        try (Scanner input = new Scanner(System.in)) {
            Menu home = new Home(input, controller);
            home.showMenu();
        } catch (NoSuchElementException e) {
            System.out.println("\n입력이 종료되었습니다.");
        }
    }
}
