package model;

import java.util.Scanner;

public class CoinAcceptor implements PaymentAxxeptor {

    @Override
    public int receivePayment() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите сумму монет для пополнения:");
        return scanner.nextInt();
    }
}