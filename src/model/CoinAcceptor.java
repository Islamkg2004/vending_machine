package model;

public class CoinAcceptor implements  PaymentAxxeptor{
    private int amount;

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public int receivePayment() {
        return amount;
    }
}
