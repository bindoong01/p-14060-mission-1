package com.back;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> sayings = new ArrayList<>();
        System.out.println("== 명언 앱 ==");

        while(true){
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("등록")){
                System.out.print("명언 : ");
                String say = sc.nextLine();
                System.out.print("작가:  ");
                String author = sc.nextLine();
                sayings.add(say);
                System.out.println(sayings.size()+"번 명언이 등록되었습니다.");
            }
            else if (cmd.equals("종료")){
                break;
            }
        }
    }
}
