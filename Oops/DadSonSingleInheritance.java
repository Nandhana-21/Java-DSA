package Oops;
class Dad {
    int money = 2000;

    void showMoney() {
        System.out.println("Dad's Money: " + money);
    }
}

class Son extends Dad {
    void buyThings() {
        System.out.println("Son is buying things");
    }
}

public class DadSonSingleInheritance {
    public static void main(String[] args) {
        Son s = new Son();

        s.showMoney();
        s.buyThings();
    }
}

