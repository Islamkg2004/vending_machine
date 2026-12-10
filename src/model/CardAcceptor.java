package model;

import java.util.Scanner;

public class CardAcceptor implements PaymentAxxeptor {

    @Override
    public int receivePayment() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите номер карты:");
        String cardNumber = scanner.nextLine();

        System.out.println("Введите одноразовый код:");
        String code = scanner.nextLine();

        System.out.println("Оплата картой прошла успешно!");

        return 100;
    }
}