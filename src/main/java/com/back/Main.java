package com.back;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<List<String>> sayings = new ArrayList<>();
        List<String> talk = new ArrayList<>();
        List<String> who = new ArrayList<>();
        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("등록")) {
                System.out.print("명언 : ");
                String say = sc.nextLine();
                System.out.print("작가:  ");
                String author = sc.nextLine();

                who.add(author);
                talk.add(say);

                sayings.add(who);
                sayings.add(talk);

                System.out.println(who.size() + "번 명언이 등록되었습니다.");

            } else if (cmd.equals("목록")) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");
                for (int i = sayings.get(0).size() - 1; i >= 0; i--) {
                    System.out.println(i + 1 + " / " + sayings.get(0).get(i) + " / " + sayings.get(1).get(i));
                }
            } else if (cmd.equals("종료")) {
                break;
            }
        }
    }
}
