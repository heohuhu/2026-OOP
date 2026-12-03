package Boundary;

import java.util.Scanner;
import java.util.List;

public class userinterface {

    private final Scanner sc = new Scanner(System.in);
    private final UiController controller;

    public userinterface(UiController controller) {
        this.controller = controller;
    }

    public void showMenu() {
        while (true) {
            System.out.println("==========================");
            System.out.println("      영상 검색 프로그램");
            System.out.println("==========================");
            System.out.println("1. 계정 생성");
            System.out.println("2. 로그인");
            System.out.println("3. 계정 삭제");
            System.out.println("4. 영상 검색");
            System.out.println("5. 프로그램 종료");
            System.out.println("==========================");

            System.out.print("메뉴 선택: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    createAccount();
                    break;

                case "2":
                    login();
                    break;

                case "3":
                    deleteAccount();
                    break;

                case "4":
                    searchVideo();
                    break;

                case "5":
                    System.out.println("프로그램을 종료합니다.");
                    return;

                default:
                    System.out.println("잘못된 입력입니다.");
            }
        }
    }

    // 계정 생성 화면
    private void createAccount() {
        System.out.println("\n=== 계정 생성 ===");

        System.out.print("아이디 입력: ");
        String id = sc.nextLine();

        System.out.print("비밀번호 입력: ");
        String password = sc.nextLine();

        System.out.println("계정 생성 정보 입력 완료");
        // 추후 C 담당자의 계정 생성 메서드 연결
    }

    // 로그인 화면
    private void login() {
        System.out.println("\n=== 로그인 ===");

        System.out.print("아이디 입력: ");
        String id = sc.nextLine();

        System.out.print("비밀번호 입력: ");
        String password = sc.nextLine();

        System.out.println("로그인 정보 입력 완료");
        // 추후 C 담당자의 로그인 메서드 연결
    }

    // 계정 삭제 화면
    private void deleteAccount() {
        System.out.println("\n=== 계정 삭제 ===");

        System.out.print("삭제할 아이디: ");
        String id = sc.nextLine();

        System.out.print("비밀번호 입력: ");
        String password = sc.nextLine();

        System.out.println("계정 삭제 정보 입력 완료");
        // 추후 C 담당자의 계정 삭제 메서드 연결
    }

    // 영상 검색 화면
    private void searchVideo() {
        System.out.println("\n=== 영상 검색 ===");

        System.out.print("검색어 입력: ");
        String keyword = sc.nextLine();

        System.out.println("검색어: " + keyword);
        // 추후 C 담당자의 영상 검색 메서드 연결
    }
}