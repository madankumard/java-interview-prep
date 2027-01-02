package com.javalab.basics.passbyvalue;

public class PassByValueRunner {

    public static void main(String[] args) {
        System.out.println("-- primitive: the method gets a copy of the number --");
        int score = 100;
        System.out.println("before: " + score);
        addBonusToNumber(score);
        System.out.println("after:  " + score);

        System.out.println("-- object: the method gets a copy of the reference, same object --");
        var asha = new Player("Asha", 100);
        System.out.println("before: " + asha);
        addBonusToPlayer(asha);
        System.out.println("after:  " + asha);

        System.out.println("-- object: reassigning the parameter only changes the copy --");
        replacePlayer(asha);
        System.out.println("after:  " + asha);

        System.out.println("-- swap: only the copies are swapped --");
        var ravi = new Player("Ravi", 80);
        System.out.println("before: first=" + asha + ", second=" + ravi);
        swap(asha, ravi);
        System.out.println("after:  first=" + asha + ", second=" + ravi);
    }

    static void addBonusToNumber(int score) {
        score += 50;
        System.out.println("inside: " + score);
    }

    static void addBonusToPlayer(Player player) {
        player.addPoints(50);
    }

    static void replacePlayer(Player player) {
        player = new Player("Ghost", 999);
        System.out.println("inside: " + player);
    }

    static void swap(Player first, Player second) {
        Player temp = first;
        first = second;
        second = temp;
    }
}
