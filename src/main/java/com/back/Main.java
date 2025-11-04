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
            String cmd = sc.nextLine().trim();

            if (cmd.equals("등록")) {
                System.out.print("명언 : ");
                String say = sc.nextLine().trim();
                System.out.print("작가:  ");
                String author = sc.nextLine().trim();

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
            } else if (cmd.contains("삭제?")) {
                Pattern num = Pattern.compile("\\d+");
                Matcher m = num.matcher(cmd);
                if (m.find()) {
                    int index = Integer.parseInt(m.group()) - 1;
                    int p_index = Integer.parseInt(m.group());
                    if (index < 0 || index >= talk.size()) {
                        System.out.println("해당 명언은 존재하지 않습니다.");
                    } else if (talk.get(index) == null) {
                        System.out.println(p_index + "번 명언은 존재하지 않습니다.");
                    } else {
                        talk.set(index, null);
                        who.set(index, null);
                        System.out.println(p_index + "번 명언이 삭제되었습니다.");
                    }
                } else {
                    System.out.println("삭제할 명언의 번호를 입력해주세요.");
                }
            } else if (cmd.contains("수정?")) {
                Pattern num2 = Pattern.compile("\\d+");
                Matcher m2 = num2.matcher(cmd);
                if (m2.find()) {
                    int index2 = Integer.parseInt(m2.group()) - 1;
                    int p_index2 = Integer.parseInt(m2.group());
                    if (index2 < 0 || index2 >= talk.size()) {
                        System.out.println("해당 명언은 존재하지 않습니다.");
                    } else if (talk.get(index2) == null) {
                        System.out.println(p_index2 + "번 명언은 존재하지 않습니다.");
                    } else {
                        System.out.print("명언 : ");
                        String newSay = sc.nextLine().trim();
                        System.out.print("작가:  ");
                        String newAuthor = sc.nextLine().trim();

                        talk.set(index2, newSay);
                        who.set(index2, newAuthor);

                        System.out.println(p_index2 + "번 명언이 수정되었습니다.");
                    }
                } else {
                    System.out.println("수정할 명언의 번호를 입력해주세요.");
                }
            } else if (cmd.equals("종료")) {
                break;
            }
        }
    }
}
