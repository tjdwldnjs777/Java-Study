package Practiceeee;

public class Practicee_04 {
    public static void main(String[] args) {

        int mytime = 201;
        if (mytime <= 200 && mytime > 100) {
            System.out.println("failure");
        } else if (mytime >= 300 || mytime < 100) {
            System.out.println("success");
        } else
            System.out.println("nothing");

        System.out.println("완료");


        int myMoney = 4;
        switch (myMoney) {
            case 1:
                System.out.println("넌 거지야");
                break;
            case 2:
                System.out.println("넌 좀 덜 거지야");
                break;
            case 3:
                System.out.println("넌 좀 덜덜 거지야");
                break;
            default:
                System.out.println("넌 부자네");
        }

        int sum = 0;
        for (int i = 0; i <= 100; i += 2) {
            sum += i;
            System.out.println(sum);
        }

        int effort = 0;
        for (int i = 0; i <= 100; i++) {
            effort += i;
            System.out.println(effort);
        }

        int money = 0;
        while (money > 0) {
            System.out.println("주식을 매수합니다.");
        }
        System.out.println("반복문 1111111");


        do {
            System.out.println("주식을 매수합니다.");
        } while (money > 0);


        int total = 0;

            for (int day= 1; day <= 10; day++) {
                total += 3000;
                System.out.println(day + "일차 매수 완료." + " 총액은 " + total);
            }
        System.out.println("오늘 매수 끝!");


    }
}
