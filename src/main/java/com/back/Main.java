package com.back;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

                System.out.println(talk.size() + "번 명언이 등록되었습니다.");

            } else if (cmd.equals("목록")) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");
                for (int i = sayings.get(0).size() - 1; i >= 0; i--) {
                    System.out.println(i + 1 + " / " + sayings.get(0).get(i) + " / " + sayings.get(1).get(i));
                }
            }
            else if(cmd.contains("삭제?")){
                Pattern num = Pattern.compile("\\d+");
                Matcher m = num.matcher(cmd);
                if (m.find()) {
                    int index = Integer.parseInt(m.group()) - 1;
                    if (index < 0 || index >= talk.size()) {
                        System.out.println("해당 명언은 존재하지 않습니다.");
                    } else {
                        talk.remove(index);
                        who.remove(index);
                        System.out.println("명언이 삭제되었습니다.");
                    }
                } else {
                    System.out.println("삭제할 명언의 번호를 입력해주세요.");
                }
            }
            else if (cmd.equals("종료")) {
                break;
            }
        }
    }
}
